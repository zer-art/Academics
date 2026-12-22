#include <stdio.h>

// Use one function to calculate three results and return them through pointers.

void doWork(int a, int b, int *sum, int *prod, int *avg);

int main()
{
    int a, b;
    printf("enter num : ");
    scanf("%d", &a);
    printf("enter secon num :");
    scanf("%d", &b);

    int sum, prod, avg;
    // Pass the addresses so doWork can store results in these variables.
    doWork(a, b, &sum, &prod, &avg);

    // The values were written by doWork and are now available in main.
    printf("sum = %d, prod = %d, avg = %d", sum, prod, avg);
    return 0;
}

void doWork(int a, int b, int *sum, int *prod, int *avg)
{
    // Dereferencing each pointer writes into the variables from main.
    *sum = a + b;
    *prod = a * b;
    *avg = (a + b) / 2; // Integer division discards any fractional part.
}