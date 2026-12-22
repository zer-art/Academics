#include <stdio.h>

/*
Concept 2: Assignment and Basic Operators
- declaration: int x;
- initialization: int x = 10;
- assignment: x = x + 5;
- compound assignment: x += 2;
- increment/decrement: x++, x--
*/

int main(void)
{
    // Declaration and initialization create x and give it its first value.
    int x = 10;

    // Print the value before applying any operators.
    printf("Initial x = %d\n", x);

    // Add 5 to x and assign the new result back to x.
    x = x + 5;
    printf("After x = x + 5, x = %d\n", x);

    // Add 2 to x using the shorter compound-assignment operator.
    x += 2;
    printf("After x += 2, x = %d\n", x);

    // Increase x by 1 using the increment operator.
    x++;
    printf("After x++, x = %d\n", x);

    // Decrease x by 1 using the decrement operator.
    x--;
    printf("After x--, x = %d\n", x);

    return 0;
}
