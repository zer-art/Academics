#include <stdio.h>

// Memory basics:
// - Every variable is stored at some memory address.
// - A pointer is a variable that stores an address.
// - A pointer variable also has its own address in memory.
/*
Terminology:
1. '*' in declaration -> pointer declarator (example: int *ptr;)
2. '*' in expression -> dereference operator (value at pointed address)
3. '&' -> address-of operator
4. %p -> format specifier to print an address (cast to (void *))
5. Pointer type should match pointee type (int* with int, float* with float, etc.)
 */

int main()
{
    int age = 24;
    int *ptr = &age; // ptr stores address of age
    int _age = *ptr; // dereference: read value at address stored in ptr

    printf("age value        = %d\n", age);
    printf("value via *ptr   = %d\n", _age);
    printf("address of age   = %p\n", (void *)&age);
    printf("value in ptr     = %p\n", (void *)ptr);
    return 0;
}
