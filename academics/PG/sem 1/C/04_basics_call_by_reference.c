#include <stdio.h>

/*
Concept 4: Call by Reference (C style using pointers)
- Pass address using '&'.
- Receive as pointer in function.
- Dereference using '*' to modify original variable.
*/

void increment_by_reference(int *n)
{
    // Dereferencing n accesses and updates the original variable in main.
    *n = *n + 1;
}

int main(void)
{
    // value is the original variable whose address will be passed.
    int value = 10;

    // &value passes the address, allowing the function to change value directly.
    printf("Before function call, value = %d\n", value);
    increment_by_reference(&value);
    printf("After function call, value = %d\n", value);
    printf("Address of value = %p\n", (void *)&value);

    return 0;
}
