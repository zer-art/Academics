#include <stdio.h>

// Function prototypes (declarations): tell the compiler about functions
// before their first use in main().
int sum(int, int);
void factIter();
long long factRe(int);

int main()
{
    int a, b, s, input;
    /*
     * Common terms:
     * 1) format specifier: tells scanf/printf the data type (%d, %lld, %f, %c, %s, ...)
     * 2) address-of operator (&): gives memory address of a variable
     * 3) value: actual data stored in memory
     * 4) return value: value sent back by a function using return
     */

    // scanf takes addresses because it must write input into variables.
    // Example: scanf("%d %d", &a, &b);
    // s = sum(a, b);

    // printf takes values to display (no '&' needed for normal variables).

    // printf("sum %d\n", s);
    // factIter();
    // printf("\n");
    printf("enter the num : ");
    scanf("%d", &input);
    printf("factorial is %lld", factRe(input));
    return 0;
}

int sum(int a, int b)
{
    // Parameters a and b are local variables in this function scope.
    int sum = a + b;
    return sum;
}

void factIter()
{
    // Iterative factorial: uses loop (while) and accumulator variable 'fact'.
    int input, fact = 1;
    printf("enter the num  : \n ");
    scanf("%d", &input);

    while (input > 1)
    {
        fact = fact * input;
        input--;
    }

    printf("factorial of the num is %d", fact);
    return;
}

long long factRe(int input)
{
    // Recursive factorial:
    // base case -> input <= 1
    // recursive case -> input * factRe(input - 1)
    if (input <= 1)
    {
        return 1;
    }
    return input * factRe(input - 1);
}
