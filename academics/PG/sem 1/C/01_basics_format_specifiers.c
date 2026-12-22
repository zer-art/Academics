#include <stdio.h>

/*
Concept 1: Format Specifiers
- Format specifier tells printf/scanf the data type.
- Common ones:
  %d   -> int
  %f   -> float (printf)
  %lf  -> double (scanf), also valid in printf
  %c   -> char
  %s   -> string (char array)
  %lld -> long long int
  %p   -> address (pointer), printed in hexadecimal style
*/

int main(void)
{
  // Variables store values that will be printed with matching format specifiers.
  int age = 21;
  float cgpa = 8.45f;
  double pi = 3.1415926535;
  char grade = 'A';
  char name[] = "Pawan";
  long long big = 9000000000LL;

  // Each format specifier tells printf how to display the corresponding value.
  printf("int (%%d): %d\n", age);
  printf("float (%%f): %f\n", cgpa);
  printf("double (%%lf): %.6lf\n", pi);
  printf("char (%%c): %c\n", grade);
  printf("string (%%s): %s\n", name);
  printf("long long (%%lld): %lld\n", big);
  // %p prints an address; (void *) converts the address to the generic pointer type expected by %p.
  printf("address (%%p): %p\n", (void *)&age);

  return 0;
}
