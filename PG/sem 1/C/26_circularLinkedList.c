#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>

struct Node { 
    int data ; 
    struct Node *next ; 
    struct Node *prev ; 
};

int main(){ 
    struct Node *head = NULL ; 
    struct Node *tail = NULL ; 
    
    struct Node **headRef = &head ;
    struct Node **tailRef = &tail ;
    return 0 ; 
}

bool isEmpty(struct Node **headRef){ 
    return *headRef == NULL ;
}

struct Node* createNode(int data){ 
    struct Node* newNode = (struct Node*)(malloc(sizeof(struct Node))) ;
    newNode -> data = data ; 
    newNode -> next =  NULL ; 
    newNode -> prev =  NULL ;  
    return newNode ; 
}

void insertAtEnds(int data , struct Node** headRef , struct Node** tailRef){ 
    struct Node* newNode = createNode(data); 
    
    if(isEmpty(headRef))
    { 
        *headRef = newNode ; 
        *tailRef = newNode ; 
        (*headRef)-> next = *tailRef; 
        (*headRef)->prev = *tailRef ;
        (*tailRef)-> prev = *headRef ; 
        (*tailRef)-> next = *headRef ; 
        return ; 
    }
    newNode->next = *headRef ;
    (*tailRef)->next = newNode ; 
    newNode->prev = *tailRef ; 
    (*headRef)->prev= newNode ; 

    *headRef = newNode ; 
    return ; 
}

void insertAtPos(int data , int pos , struct Node **headRef , struct Node **tailRef){ 
   
    if(pos == 0 ){ 
        insertAtEnds(data, headRef, tailRef) ;
        return ; 
    }
    struct Node *temp = *headRef ; 
    for(int i = 0 ; i<pos-1;i++){ 
        temp = temp-> next ; 
    }
    
    if(temp == *headRef ){ 
        printf("out of bounds ") ; 
        return ; 
    }
    struct Node* newNode = createNode(data);  
    
    if(isEmpty(headRef))
    { 
        *headRef = newNode ; 
        *tailRef = newNode ; 
        (*headRef)->prev = *tailRef ;
        (*tailRef)-> next = *headRef ; 
        return ; 
    }
    
    newNode->next = temp->next ; 
    temp->next = newNode ;
    newNode->prev = temp ; 
    newNode->next->prev = newNode ;

    return ; 
}

