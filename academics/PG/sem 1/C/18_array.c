#include <stdio.h>
// collection of same data type 
// Storage size will depends on compiler in 32 bit for each int 4 byte are stored 
int main (){ 
    int marks[3] ; // declaration of array of 3 sizes 
    int a[]= {1,2,3,3,4} ;

    // c dont have the inbuilt length function so you have to built it  😑
    size_t size = sizeof(marks)/ sizeof(marks[0]) ; 
    
    for (int i = 0; i < size; i++) { 
        printf("enter the marks of math: ");
        scanf("%d", &marks[i]); 
        printf("marks stored in %d is %d\n", i, marks[i]); 
    }
    
    return 0 ;
}