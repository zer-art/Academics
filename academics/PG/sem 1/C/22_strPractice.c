#include <stdio.h>
#include <string.h>

void salting(char *str) ; 

// Salting -> Its a process in which we add a defined string in random position of the secured string like password to make it more imposible to know what is the real password  
// In the specifc question we need to do salting in the end of the password 

int main() {
    // 1. Declare a 100-byte character array (not an array of pointers)
    char str[100]; 
    
    printf("enter the password : ");
    // 2. Read up to 20 chars directly into the buffer
    if (fgets(str, sizeof(str), stdin) != NULL) {
        // 3. Strip the trailing newline added by fgets
        str[strcspn(str, "\n")] = '\0';
        
        salting(str);
        puts(str);
    }
    
    return 0;
}

void salting(char *str) {
    // 4. Properly declare a null-terminated string literal
    char salt[] = "123"; 
    
    // 5. Append salt directly in place
    strcat(str, salt); 
}