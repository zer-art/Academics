#include <stdio.h>

// A pointer stores the address of another variable.
// A double pointer stores the address of a pointer.
int main()
{
    int i, *ptr, **pptr;
    i = 5;
    ptr = &i;    // ptr stores the address of i.
    pptr = &ptr; // pptr stores the address of ptr.

    // *pptr gives ptr, and **pptr follows ptr to get the value of i.
    printf("value at i via pointer pointing at another pointer : \n %d", **pptr);
    return 0;
}