from io import BytesIO
from pathlib import Path

import numpy as np
import tensorflow as tf
from fastapi import FastAPI, File, HTTPException, UploadFile
from fastapi.middleware.cors import CORSMiddleware
from PIL import Image, UnidentifiedImageError

ROOT = Path(__file__).resolve().parents[1]
MAX_IMAGE_BYTES = 10 * 1024 * 1024
ALLOWED_TYPES = {"image/jpeg", "image/png", "image/webp"}

preprocessor = tf.keras.models.load_model(ROOT / "models" / "preprocessor.h5")
classifier = tf.keras.models.load_model(
    ROOT / "models" / "my_pneumonia_classifier_sequential_model.h5"
)

app = FastAPI(title="Pneumonia Detection API", version="1.0.0")
app.add_middleware(
    CORSMiddleware,
    allow_origins=["http://localhost:5173"],
    allow_credentials=True,
    allow_methods=["GET", "POST"],
    allow_headers=["*"],
)


@app.get("/api/health")
def health() -> dict[str, str]:
    return {"status": "ok", "model": "ready"}


@app.post("/api/predict")
async def predict(file: UploadFile = File(...)) -> dict[str, object]:
    if file.content_type not in ALLOWED_TYPES:
        raise HTTPException(
            status_code=415,
            detail="Please upload a JPEG, PNG, or WebP chest X-ray.",
        )

    image_bytes = await file.read()
    if not image_bytes:
        raise HTTPException(status_code=400, detail="The uploaded file is empty.")
    if len(image_bytes) > MAX_IMAGE_BYTES:
        raise HTTPException(status_code=413, detail="Images must be smaller than 10 MB.")

    try:
        image = Image.open(BytesIO(image_bytes)).convert("RGB")
    except (UnidentifiedImageError, OSError) as exc:
        raise HTTPException(status_code=400, detail="The uploaded file is not a valid image.") from exc

    image_array = np.expand_dims(tf.keras.utils.img_to_array(image), axis=0)
    processed = preprocessor(image_array, training=False)
    probabilities = classifier(processed, training=False).numpy()[0]
    predicted_index = int(np.argmax(probabilities))
    label = "PNEUMONIA" if predicted_index == 1 else "NORMAL"

    return {
        "label": label,
        "confidence": round(float(probabilities[predicted_index]) * 100, 2),
        "probabilities": {
            "normal": round(float(probabilities[0]) * 100, 2),
            "pneumonia": round(float(probabilities[1]) * 100, 2),
        },
        "filename": file.filename or "uploaded-image",
    }
