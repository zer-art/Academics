#include <stdio.h>

int main(){ 
    int age = 22 ; 
    int *ptr ; 

    //pointers can be incremented and decremented 
    // It incremented with the same values as its data type 
    // eg for interger it will incment with 4 byte so 
    // if its --> 200 and we ptr ++ then -->204 
    
    ptr = &age ;  
    printf("ptr = %p\n", ptr); 
    ptr++ ; 
    printf("ptr = %p\n", ptr); 
    

    // we can also calculate difference between two pointers and also compare them 
    int age1 = 34;
    int *ptr1 = &age1 ;

    // we can only calculate difference of pointer of same type 
    printf("difference %td\n" , ptr-ptr1) ; 

    // Different datatypes wont through a erorr but that will always be false 
    ptr1 = &age ;
    printf("Compare %b\n ", ptr==ptr1); 


    // Array is a pointer -> and it points towards the first element of the array  
    // eg : int *ptr = &arr[0]; 
    //      int *ptr = arr ;
    // Both the statements are the same 

    int arr[3] ;
    int *_ptr = &arr[0] ; 
    for (int i = 0 ; i <3 ; i++ ){ 
        printf("Index %d :", i); 
        scanf("%d\n", _ptr+i);
    }

    for (int i = 0 ; i <3 ; i++ ){ 
        printf("Index %d :", i);
        printf("Value %d\n", *(_ptr+i)); 
    }

    return  0 ;
    
}