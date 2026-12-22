#include <stdio.h>

/*
Concept 3: Call by Value
- Function gets a copy of argument.
- Changes inside function do NOT change original variable in caller.
*/

void increment_by_value(int n)
{
    // n is a copy, so changing it does not change value in main.
    n = n + 1;
    printf("Inside function, n = %d\n", n);
}

int main(void)
{
    // value is the original variable owned by main.
    int value = 10;

    // The value is copied into the function parameter n.
    printf("Before function call, value = %d\n", value);
    increment_by_value(value);
    printf("After function call, value = %d\n", value);

    return 0;
}
