#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>

struct Node { 
    int data ;
    struct Node* next;
    struct Node* prev;
    
};

int main(){ 
    struct Node* head = NULL ;
    struct Node* tail = NULL ;

    struct Node **headRef = &head;
    struct Node **tailRef = &tail ; 

    
    return 0 ; 
}

struct Node* createNode(int data){ 
    struct Node *newNode =  (struct Node*)(malloc(sizeof(struct Node))) ; 
    newNode->data = data ;
    newNode->next = NULL ;
    newNode->prev = NULL ;
    return  newNode;
}

bool isEmpty(struct Node** headRef){ 
    return *headRef == NULL;
}


void insertNodeAtFirst(int data , struct Node** headRef , struct Node** tailRef ){ 
    struct Node *newNode = createNode(data);
    if(isEmpty (headRef)){ 
        *headRef = newNode ; 
        *tailRef = newNode ;
        return ; 
    }

    newNode->next = *headRef;
    (*headRef)->prev = newNode;
    *headRef = newNode ; 
    return ; 
}

void insertAtEnd(int data ,struct Node** headRef , struct Node** tailRef ){ 
    struct Node* newNode = createNode(data);
    if(isEmpty(headRef)){
        *headRef = newNode ; 
        *tailRef = newNode ;
        return ; 
    }

    (*tailRef)->next = newNode ; 
    newNode->prev = *tailRef ;
    *tailRef = newNode ;
    return; 
}

void insertAtPos(int data , int pos , struct Node** headRef ,struct Node** tailRef ){ 
    
    if(pos == 0){ 
        insertNodeAtFirst(data, headRef, tailRef);
        return; 
    }
    struct Node* temp = *headRef; 
    for (int i = 0 ; temp != NULL && i < pos - 1 ; i++){ 
        temp = temp->next ;
    }
    
    if(temp == NULL){ 
        printf("out of bound position");
        return ;
    }
    
    if(temp == *tailRef){ 
        insertAtEnd(data,headRef, tailRef);
        return ; 
    }
    struct Node *newNode = createNode(data) ;
    newNode->next = temp->next ; 
    temp->next = newNode ; 
    newNode->prev = temp ; 
    newNode->next->prev = newNode ;
}

void delAtEnd(struct Node** headRef ,struct Node** tailRef){ 
    if(isEmpty(headRef)){ 
        printf("Nothing to delete");
        return;
    }
    if((*headRef)->next == NULL){ 
        free(*headRef);
        *tailRef = NULL ; 
        *headRef = NULL ; 
        return ; 
    }
    struct Node *temp = *tailRef  ; 
    (*tailRef) = (*tailRef)->prev ; 
    (*tailRef)->next = NULL;
    temp->prev = NULL ;
    free(temp); 
    temp = NULL; 
}

void delAtBegin(struct Node** headRef ,struct Node** tailRef){ 
    if(isEmpty(headRef)){ 
        printf("Nothing to delete");
        return;
    }
    if((*headRef)->next == NULL){ 
        free(*headRef);
        *tailRef = NULL ; 
        *headRef = NULL ; 
        return ; 
    }
    struct Node *temp = *headRef ; 
    *headRef = (*headRef)->next ;
    (*headRef)->prev = NULL ;
    temp->next = NULL ;
    free(temp);
    temp = NULL ; 
}

void delAtPos(int pos , struct Node** headRef ,struct Node** tailRef){
    if(pos == 0){ 
        delAtBegin( headRef, tailRef);
        return; 
    }
    struct Node* temp = *headRef; 
    for (int i = 0 ; temp != NULL && i < pos - 1 ; i++){ 
        temp = temp->next ;
    }
    
    if(temp == NULL || temp->next == NULL){ 
        printf("out of bound position");
        return ;
    }
    
    if(temp->next == *tailRef){ 
        delAtEnd(headRef,tailRef);
        return ; 
    }
    struct Node* toDelete = temp->next ; 
    temp->next = toDelete->next ; 
    toDelete->next->prev = temp ;
    toDelete->next = NULL ; 
    toDelete->prev = NULL ; 
    free(toDelete);
    toDelete = NULL ; 
}