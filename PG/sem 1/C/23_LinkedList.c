#include <stdio.h>
#include <stdlib.h>

struct Node* createNodeAtEnd(int data , struct Node* Head);
void insertAtEnd(struct Node** Headref , struct Node **Tailref , int data);
void printLL(struct Node* Head);

int main(){ 
    struct Node* Head = NULL ; 
    struct Node* Tail = NULL ; 
    insertAtEnd(&Head, &Tail, 20);
    insertAtEnd(&Head, &Tail, 30);
    insertAtEnd(&Head, &Tail, 40);
    printLL(Head);
    return 0 ; 
}

struct Node{
    int data ; 
    struct Node* next ;    
};

/* 
struct Node* createNodeAtEnd(int data , struct Node* Head){
    struct Node * newNode = (struct Node *)malloc(sizeof(struct Node)) ;
    if(Head == NULL){
       newNode->data = data ; 
       newNode->next = NULL ;  
       Head = newNode ; 
       return Head ;
   } 
   struct Node *Temp = Head ; 
   while (Temp->next != NULL){ 
       Temp = Temp->next ;
   }
   newNode->data = data; 
   newNode-> next = NULL ;
   Temp -> next = newNode ; 
   return Head ;
}
*/

void printLL(struct Node* Head) { 
    struct Node *temp = Head;
    while (temp != NULL) { 
        printf("%d -> ", temp->data);
        temp = temp->next;
    }
    printf("NULL\n");
}

struct Node* createNode(int data){ 
    // struct Node *newNode declares a pointer variable named newNode that is designed to hold the memory address of a struct Node type object.
    // malloc(sizeof(struct Node)) dynamically allocates an unnamed block of memory on the heap just large enough to fit one struct Node
    struct Node *newNode = (struct Node *)malloc(sizeof(struct Node));
    (*newNode).data = data ; 
    /*
     the arrow operator -> already handles dereferencing (*) automatically.
     In C:
     newNode->data is exact shorthand for (*newNode).data
     The -> operator does two steps in one: 
     it dereferences the pointer to reach the container, then accesses the data member inside it.
     If you wrote *newNode->data, operator precedence would cause an error:
     The arrow operator -> has higher precedence than the dereference operator *.
     The compiler would treat *newNode->data as *(newNode->data).
     Because data is an int (not a pointer), trying to dereference it causes a compilation failure.
     Use dot (.) when you have the actual struct instance, and arrow (->) when you have a pointer to the struct.
     */
    newNode->next = NULL ;
   return newNode; 
}

void insertAtEnd(struct Node** Headref , struct Node **Tailref , int data){ 
    struct Node *newNode = createNode(data); 
    if (*Headref == NULL){ 
        *Headref = newNode ; 
        *Tailref = newNode ; 
        return ; 
    }
   (*Tailref)->next = newNode ;
    *Tailref = newNode ; 
}
