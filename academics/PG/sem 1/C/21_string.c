#include <stdio.h>
// #include <string.h> 
// this liberary contains many string functions like strcpy for copy 

void printString(char name []) ; 

int main(){ 
    char firstName[] = "pawan" ; 
    char lastName[] = "parida" ;   

    printString(firstName) ; 
    printString(lastName) ;
    
    // string is also a pointer as its a array of character 

    printString(&firstName[0]) ;

    // print string as a string in a single go 
    printf("%s\n" , firstName) ; 
    printf("%s\n" , &firstName[0]) ; 

    // scanf() cannot enter multiple words together so we need to use gets() and puts() thats why c is trash 
    // gets is a gets() outdated thats why we use fgets( )
    char str[100] ; 
    // 10 is the limit of charcter can be entered
    // stdin -> standard input when we do not have a specified file where we want to enter the string we use this 
    fgets(str ,10,stdin); 
    puts(str); 


    // defining string using pointer 
    // Store string in memory & the assigned address is stored in the char pointer 'str'
    char *str0= "Hello World"; //can be reinitialized
    puts(str0) ; 
    char str1[] = "Hello World"; //cannot be reinitialized 
    puts(str1) ;
   
    str0 = "world hello" ;
    puts(str0);
    return 0 ; 
     
}

// print using char by char 
void printString(char name []){ 
    // \0 meant null in c  
    for(int i = 0 ;name[i] != '\0' ;i++ ){
        printf("%c" , name[i]) ;
    } 
    printf("\n") ;
}