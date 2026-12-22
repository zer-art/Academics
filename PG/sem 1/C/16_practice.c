#include <stdio.h>

// A value parameter creates a new local variable with a different address.
// A pointer parameter receives the caller's address.

void printAddress(int n);
void _printAddress(int *n);

int main()
{
    int n = 4;
    printf("%p\n", &n); // Address of the original n in main.

    // n is copied into printAddress, so the parameter has another address.
    printAddress(n);

    // Passing &n gives _printAddress the address of the original n.
    _printAddress(&n);
    return 0;
}

void printAddress(int n)
{
    // This n is a separate local copy created by call by value.
    printf("%p\n", &n);
}

void _printAddress(int *n)
{
    // n stores the caller's address, so it matches &n from main.
    printf("%p\n", n);
}