#include <stdio.h>
// Compare swapping by value with swapping through pointers.

void swap(int, int);
void _swap(int *a, int *b);

int main()
{
    int a, b;
    a = 1;
    b = 2;

    // swap receives copies, so the original a and b do not change.
    swap(a, b);
    printf("a %d \n"
           "b %d \n",
           a, b);

    // _swap receives the addresses and changes the original variables.
    _swap(&a, &b);
    printf("a %d \n"
           "b %d\n",
           a, b);
    return 0;
}

void swap(int a, int b)
{
    int c;
    c = a;
    a = b;
    b = c;
    // Only local copies were exchanged.
    return;
}

void _swap(int *a, int *b)
{
    int c;
    c = *a;  // Read the value stored at address a.
    *a = *b; // Write b's value into the original a.
    *b = c;  // Write the saved a value into the original b.
    return;
}
