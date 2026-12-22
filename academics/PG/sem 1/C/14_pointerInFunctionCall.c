#include <stdio.h>

// This program compares passing a value with passing an address to a function.

void square(int n);
void _square(int *n);

int main()
{
    int *ptr;
    int num = 4;

    ptr = &num; // ptr stores the address of num.

    // Call by value passes a copy of num, so square cannot change num.
    square(num);              // num is the argument; n is the function parameter.
    printf("num %d \n", num); // The original num is still 4.

    // Passing an address lets _square access and change the original num.
    _square(ptr);             // ptr contains the address of num.
    printf("num %d \n", num); // num is now updated to 16.
    return 0;
}

void square(int n)
{ // int n --> formal argument , parameter
    // n is a local copy, so this assignment does not change num in main.
    n = n * n;
    printf("square %d \n", n);
    return;
}

void _square(int *n)
{ // int *n --> formal argument , parameter
    // *n dereferences the pointer and accesses the original value.
    (*n) = (*n) * (*n);
    printf("square %d \n", *n);
    return;
}