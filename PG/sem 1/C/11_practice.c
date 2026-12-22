#include <stdio.h>

// Goal: understand relation between variable, pointer, and dereference updates.

int main()
{
    int *ptr; // pointer to int
    int x;    // normal int variable

    ptr = &x; // address binding: ptr now points to x
    *ptr = 0; // write through pointer (same as x = 0)

    printf(" x = %d\n", x);       // 0
    printf(" *ptr = %d\n", *ptr); // 0

    *ptr += 5;                    // compound assignment through dereference (x becomes 5)
    printf(" x = %d\n", x);       // 5
    printf(" *ptr = %d\n", *ptr); // 5

    (*ptr)++;                     // post-increment on pointed value (x becomes 6)
    printf(" x = %d\n", x);       // 6
    printf(" *ptr = %d\n", *ptr); // 6
} 