#include <stdio.h>

/*
Concept 6: Single Pointer
- pointer: variable that stores an address.
- '&' gives address of variable.
- '*' dereferences pointer to access value at that address.
*/

int main(void)
{
    // score stores the actual integer value.
    int score = 99;
    // ptr stores the address of score.
    int *ptr = &score;

    // Read the value directly from score.
    printf("score value = %d\n", score);
    // &score produces score's memory address.
    printf("address of score (&score) = %p\n", (void *)&score);
    // ptr contains the same address stored in &score.
    printf("value in ptr (stored address) = %p\n", (void *)ptr);
    // *ptr follows the address and reads score's value.
    printf("value via *ptr = %d\n", *ptr);

    // Dereferencing ptr changes score through its address.
    *ptr = 120;
    printf("After *ptr = 120, score = %d\n", score);

    return 0;
}
