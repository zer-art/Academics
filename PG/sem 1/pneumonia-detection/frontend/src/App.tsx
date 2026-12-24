import { ChangeEvent, DragEvent, useState } from "react";

type Prediction = {
  label: "NORMAL" | "PNEUMONIA";
  confidence: number;
  probabilities: { normal: number; pneumonia: number };
  filename: string;
};

const API_URL = "http://localhost:8000";

function App() {
  const [file, setFile] = useState<File | null>(null);
  const [preview, setPreview] = useState<string | null>(null);
  const [prediction, setPrediction] = useState<Prediction | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const selectFile = (nextFile?: File) => {
    if (!nextFile) return;
    if (!["image/jpeg", "image/png", "image/webp"].includes(nextFile.type)) {
      setError("Choose a JPEG, PNG, or WebP image.");
      return;
    }
    setFile(nextFile);
    setPreview(URL.createObjectURL(nextFile));
    setPrediction(null);
    setError("");
  };

  const onInput = (event: ChangeEvent<HTMLInputElement>) => selectFile(event.target.files?.[0]);
  const onDrop = (event: DragEvent<HTMLLabelElement>) => {
    event.preventDefault();
    selectFile(event.dataTransfer.files[0]);
  };

  const analyze = async () => {
    if (!file) return;
    setLoading(true);
    setError("");
    const body = new FormData();
    body.append("file", file);
    try {
      const response = await fetch(`${API_URL}/api/predict`, { method: "POST", body });
      const data = await response.json();
      if (!response.ok) throw new Error(data.detail ?? "Analysis failed.");
      setPrediction(data);
    } catch (requestError) {
      setError(requestError instanceof Error ? requestError.message : "Could not connect to the API.");
    } finally {
      setLoading(false);
    }
  };

  const reset = () => {
    setFile(null);
    setPreview(null);
    setPrediction(null);
    setError("");
  };

  return (
    <main>
      <nav className="nav">
        <div className="brand"><span className="brand-mark">+</span><span>Clarity<span className="brand-dot">.</span></span></div>
        <div className="nav-meta"><span className="status-dot" /> Model online <span className="divider" /> CNN v1.0</div>
      </nav>

      <section className="hero">
        <div className="eyebrow"><span className="eyebrow-line" /> AI-ASSISTED SCREENING</div>
        <h1>Read the image.<br /><em>See the difference.</em></h1>
        <p className="subtitle">Upload a chest X-ray to get an instant, model-assisted screening result. Built to support clinical judgment, not replace it.</p>
      </section>

      <section className="workspace">
        <div className="upload-column">
          <div className="section-label"><span>01</span> UPLOAD IMAGE</div>
          <label className={`dropzone ${preview ? "has-preview" : ""}`} onDragOver={(event) => event.preventDefault()} onDrop={onDrop}>
            <input type="file" accept="image/jpeg,image/png,image/webp" onChange={onInput} />
            {preview ? (
              <img src={preview} alt="Uploaded chest X-ray preview" />
            ) : (
              <div className="drop-copy"><div className="upload-icon">↑</div><strong>Drop your X-ray here</strong><span>or click to browse from your device</span><small>JPG, PNG or WebP · max 10 MB</small></div>
            )}
          </label>
          {file && <div className="file-row"><span className="file-icon">▧</span><span>{file.name}</span><button onClick={reset} aria-label="Remove image">×</button></div>}
          {error && <p className="error">{error}</p>}
          <button className="analyze-button" disabled={!file || loading} onClick={analyze}>{loading ? "Analyzing..." : "Analyze image"} <span>→</span></button>
        </div>

        <div className="result-column">
          <div className="section-label"><span>02</span> SCREENING RESULT</div>
          <div className={`result-card ${prediction ? "complete" : ""}`}>
            {!prediction ? (
              <div className="empty-result"><div className="scan-icon">⌁</div><strong>Your result will appear here</strong><span>Upload an image to begin the analysis</span></div>
            ) : (
              <div className="result-content">
                <div className={`result-badge ${prediction.label.toLowerCase()}`}><span className="badge-dot" /> {prediction.label === "PNEUMONIA" ? "Pneumonia detected" : "No pneumonia detected"}</div>
                <div className="confidence"><span>MODEL CONFIDENCE</span><strong>{prediction.confidence}%</strong></div>
                <div className="bar"><span style={{ width: `${prediction.confidence}%` }} /></div>
                <div className="probability-row"><span>Normal</span><span>{prediction.probabilities.normal}%</span></div>
                <div className="probability-row"><span>Pneumonia</span><span>{prediction.probabilities.pneumonia}%</span></div>
                <p className="disclaimer">This is an AI-assisted screening result. Please consult a qualified healthcare professional for diagnosis and treatment decisions.</p>
              </div>
            )}
          </div>
        </div>
      </section>
      <footer><span>CLARITY / PNEUMONIA DETECTION</span><span>Validation accuracy <b>93.69%</b></span><span>For research use only</span></footer>
    </main>
  );
}

export default App;
