#include <stdio.h>

int main()
{
    // 1) NORMAL VARIABLE
    // 'price' stores the actual float value.
    float price = 100.13;

    // 2) POINTER (single level)
    // ptr can store address of a float variable.
    float *ptr;

    // 3) POINTER TO POINTER (double pointer)
    // pptr can store address of a float pointer.
    float **pptr;

    // Address assignment:

    // ptr -> price
    ptr = &price;

    // pptr -> ptr -> price
    pptr = &ptr;

    // Dereference chain:
    // *ptr   gives value of price
    // **pptr also gives value of price
    printf("price value      = %.2f\n", price);
    printf("value via *ptr   = %.2f\n", *ptr);
    printf("value via **pptr = %.2f\n", **pptr);
    // %p prints a memory address. The (void *) cast gives printf a generic
    // pointer type, which is the type required by %p for safely displaying it.
    printf("address of price = %p\n", (void *)&price);
    printf("value in ptr     = %p\n", (void *)ptr);
    printf("address of ptr   = %p\n", (void *)&ptr);
    printf("value in pptr    = %p\n", (void *)pptr);

    // All of these modify same final value:
    // price = 200.00;
    // *ptr = 200.00;
    // **pptr = 200.00;

    return 0;
}