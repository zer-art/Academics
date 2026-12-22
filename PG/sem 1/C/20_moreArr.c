#include <stdio.h>

/*
    This file demonstrates several important array and pointer ideas in C:
    - reversing an array
    - printing an array recursively
    - generating Fibonacci numbers in an array
    - flattening a 2D array and printing it row by row
    - filling a 2D table using recursion
*/

void rev(int arr[], int size);
void printArr(int arr[], int size);
void fib(int arr[], int size, int index);
void print2DRecursiveFlat(int *arr, int rows, int cols, int index);
void Table(int arr[][10], int factor[], int r, int row, int col);

int main()
{
    /*
        1) Reverse an array and print it before and after
        The array is stored in contiguous memory, so pointer arithmetic can move through it.
    */
    int arr[] = {2, 14, 15, 523, 63, 21, 5, 63, 3};
    int size = sizeof(arr) / sizeof(arr[0]);

    printf("Original array: ");
    printArr(arr, size);
    printf("\n");

    rev(arr, size);
    printf("Reversed array: ");
    printArr(arr, size);
    printf("\n");

    /*
        2) Create Fibonacci numbers dynamically from user input
        fibArr[0] = 0 and fibArr[1] = 1 are the starting values.
        Then the recursive function fills the rest using:
        arr[index] = arr[index - 1] + arr[index - 2]
    */
    int s;
    if (scanf("%d", &s) == 1 && s > 0)
    {
        int fibArr[s];
        fibArr[0] = 0;

        if (s > 1)
        {
            fibArr[1] = 1;
        }

        if (s > 2)
        {
            fib(fibArr, s, 2);
        }

        printf("Fibonacci series: ");
        printArr(fibArr, s);
        printf("\n");
    }

    /*
        3) Fill a 2D array as a table and print it in flattened order
        t is a 4 x 10 matrix, and each row is multiplied by a factor from f[]
        Example: row 0 uses factor[0] * (col + 1)
    */
    int t[4][10];
    int f[] = {3, 25, 12, 35};
    int total_rows = 4;
    int total_cols = 10;

    // Fill the 2D table recursively: row by row, column by column
    Table(t, f, total_rows, 0, 0);

    // Print the flattened memory layout of the 2D array
    printf("2D table printed in flat form:\n");
    print2DRecursiveFlat(&t[0][0], total_rows, total_cols, 0);

    return 0;
}

/*
    Reverses the array in place by swapping elements from both ends.
    Example: [1, 2, 3, 4] -> [4, 3, 2, 1]
*/
void rev(int arr[], int size)
{
    int last_index = size - 1;

    for (int i = 0; i < size / 2; i++)
    {
        int temp = arr[i];
        arr[i] = arr[last_index];
        arr[last_index] = temp;
        last_index--;
    }
}

/*
    Prints the array recursively.
    The function uses pointer arithmetic: arr + 1 points to the next element.
*/
void printArr(int arr[], int size)
{
    if (size <= 0)
    {
        return;
    }

    printf("%d ", *arr);
    printArr(arr + 1, size - 1);
}

/*
    Prints all elements of a 2D array stored in row-major order.
    Since the array is stored continuously in memory, it can be treated as a 1D pointer.
    A new line is inserted after each row ends.
*/
void print2DRecursiveFlat(int *arr, int rows, int cols, int index)
{
    if (index >= rows * cols)
    {
        return;
    }

    printf("%d ", arr[index]);

    if ((index + 1) % cols == 0)
    {
        printf("\n");
    }

    print2DRecursiveFlat(arr, rows, cols, index + 1);
}

/*
    Fills the Fibonacci array recursively.
    Every element after the first two is the sum of the previous two numbers.
*/
void fib(int arr[], int size, int index)
{
    if (index >= size)
    {
        return;
    }

    arr[index] = arr[index - 1] + arr[index - 2];
    fib(arr, size, index + 1);
}

/*
    Fills a 2D table with values like:
    row 0 -> factor[0] * 1, factor[0] * 2, ..., factor[0] * 10
    row 1 -> factor[1] * 1, factor[1] * 2, ..., factor[1] * 10
    and so on.

    arr is declared as int arr[][10], which means each row has 10 columns.
    The recursion moves through every row and every column.
*/
void Table(int arr[][10], int factor[], int r, int row, int col)
{
    if (row >= r)
    {
        return;
    }

    // If the current row is complete, move to the next row and reset the column.
    if (col >= 10)
    {
        Table(arr, factor, r, row + 1, 0);
        return;
    }

    arr[row][col] = factor[row] * (col + 1);
    Table(arr, factor, r, row, col + 1);
}