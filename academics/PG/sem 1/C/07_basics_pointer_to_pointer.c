#include <stdio.h>

/*
Concept 7: Pointer to Pointer
- int *p stores address of int.
- int **pp stores address of int pointer.
- **pp reaches original int value.
*/

int main(void)
{
    // n stores the original integer value.
    int n = 42;
    // p stores the address of n.
    int *p = &n;
    // pp stores the address of the pointer p.
    int **pp = &p;

    // Each dereference removes one pointer level to reach n's value.
    printf("n = %d\n", n);
    printf("*p = %d\n", *p);
    printf("**pp = %d\n", **pp);

    // These expressions print the addresses held by n, p, and pp.
    printf("&n = %p\n", (void *)&n);
    printf("p = %p\n", (void *)p);
    printf("&p = %p\n", (void *)&p);
    printf("pp = %p\n", (void *)pp);

    // Two dereferences follow pp to p and then to n, changing n through both pointers.
    **pp = 500;
    printf("After **pp = 500, n = %d\n", n);

    return 0;
}
