#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>

struct Node { 
    int data ; 
    struct Node * next ; 
} ; 

struct Node* createNode(int data) ; 
struct Node* insertAtBegining(int data , struct Node** headRef ) ;
void insertAtEnd(struct Node **head , struct Node **tail , int data ) ; 
void printLL(struct Node *head) ; 
struct Node* deleteInBegin(struct Node **headRef) ; 
void deleteAtEnd(struct Node **headRef , struct Node **tailRef) ;

int main(){ 
    struct Node *head = NULL ; 
    struct Node *tail = NULL ;
    struct Node **headRef = &head ; 
    struct Node **tailRef = &tail ;
    
    insertAtEnd(headRef,tailRef , 20) ; 
    insertAtEnd(headRef,tailRef , 30) ; 
    head = insertAtBegining( 10 , headRef) ;
    head = insertAtBegining( 5 , headRef) ;
    head = insertAtBegining( 10 , headRef) ;
    insertAtEnd(headRef,tailRef , 40) ; 
    head = deleteInBegin(headRef);
    deleteAtEnd(headRef, tailRef) ; 
    
    printLL(head);
    return 0 ;
}

struct Node* createNode(int data){ 
    struct Node* newNode = (struct Node*)(malloc(sizeof(struct Node))) ;
    newNode->data = data ; 
    (*newNode).next = NULL ;
    return  newNode;
}

void insertAtEnd(struct Node **head , struct Node **tail , int data ){ 
    struct Node* newNode = createNode(data) ; 
    if(*head == NULL){ 
        *head = newNode ;
        *tail = newNode ; 
        return ; 
    }
    
    (*tail)->next = newNode ; 
    *tail = newNode ; 
    return  ; 
}   

struct Node* insertAtBegining(int data , struct Node** headRef ){ 
    struct  Node* newNode = createNode(data) ; 
    if (*headRef == NULL){ 
        *headRef = newNode ; 
        return *headRef; 
    }
    newNode->next = *headRef ;
    *headRef = newNode ; 
    return *headRef; 
}

void printLL(struct Node *head){ 
    struct Node *temp = head  ; 
    while (temp != NULL){ 
        printf("%d -> " , temp->data) ; 
        temp = temp->next ;
    }
    printf("Null");
}

struct Node* deleteInBegin(struct Node **headRef){ 
    if(*headRef == NULL){ 
        printf("nothing to remove"); 
        return NULL; 
    }
    if((*headRef)->next == NULL){ 
        struct Node *temp = *headRef ;
        *headRef = NULL ; 
        free(temp); 
        temp = NULL ; 
        return *headRef; 
    }

    struct Node *temp = *headRef ; 
    // if not done then it becomes dangling pointer 
    // dangling pointer is a poniter that pointing towards empty space and if called by mistake shows an unexpected behaviour in code 
    *headRef =  (*headRef)->next ;    
    free(temp) ; 
    temp = NULL ; 
    return  *headRef;
}

bool isEmpty(struct Node **headRef){ 
    return *headRef == NULL;
}

void deleteAtEnd(struct Node **headRef , struct Node **tailRef){ 
    if(isEmpty(headRef)){ 
        printf("No element") ; 
        return ;
    }
    if((*headRef)->next == NULL){ 
        struct Node *temp = *headRef ;
        *headRef = NULL ; 
        free(temp); 
        temp = NULL ; 
    }
    struct Node *temp = *headRef ; 
    while((temp)->next!= *tailRef){ 
        temp = temp->next ; 
    }
    struct Node* tempE = *tailRef ;
    *tailRef =  temp ; 
    (*tailRef)->next = NULL ; 
    free(tempE);
    tempE = NULL ; 
    temp = NULL ; 
    return ;
}