#include <stdio.h>

/*
Index file (optimized after splitting into multi-file series)

Use the new serial study files in this order:
1) 01_basics_format_specifiers.c
2) 02_basics_operators_and_assignment.c
3) 03_basics_call_by_value.c
4) 04_basics_call_by_reference.c
5) 05_basics_array_and_pointer_relation.c
6) 06_basics_single_pointer.c
7) 07_basics_pointer_to_pointer.c
8) 08_basics_terms_quick_reference.c

Compile one file at a time (example):
gcc 01_basics_format_specifiers.c -o compiled/01_basics_format_specifiers.out
*/

int main(void)
{
    // This index message points learners to the numbered study files.
    printf("This file is now an index.\n");
    // The files should be studied in order from 01 through 08.
    printf("Open the 01 to 08 basics files and run them in order.\n");
    return 0;
}
