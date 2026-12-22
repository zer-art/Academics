#include <stdio.h>

/*
Concept 5: Array and Pointer Relation
- Array name usually decays to pointer to first element.
- arr[2] is same value as *(arr + 2).
*/

int main(void)
{
    // The array contains four integer elements stored next to each other in memory.
    int arr[4] = {11, 22, 33, 44};

    // Index 0 accesses the first element of the array.
    printf("arr[0] = %d\n", arr[0]);
    // The array name points to its first element in this expression.
    printf("*arr = %d\n", *arr);
    // Index 2 accesses the third element of the array.
    printf("arr[2] = %d\n", arr[2]);
    // Move two integer positions from the first element, then dereference it.
    printf("*(arr + 2) = %d\n", *(arr + 2));

    // arr is converted to the address of its first element when passed to printf.
    printf("arr (address of first element) = %p\n", (void *)arr);
    printf("&arr[0] = %p\n", (void *)&arr[0]);

    return 0;
}
