#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>

struct Node { 
    int data ; 
    struct Node *next; 
};

struct Queue { 
    struct Node* front ; 
    struct Node* rear ;
    int cap ; 
    int count ; 
};

bool isEmpty(struct Queue* queue );
bool isFull(struct Queue* queue) ;
struct Node* createNode(struct Queue* queue , int data);
void enque(struct Queue* queue , int data);
int denque(struct Queue* queue ); 
void peek(struct Queue* queue ) ;


int main(){ 
    struct Queue queue ;
    queue.front = NULL ; 
    queue.rear = NULL ; 
    queue.count = 0 ; 
    printf("Enter the capacity\n");
    scanf("%d" ,&queue.cap);

    enque(&queue , 70);
    enque(&queue , 30);
    enque(&queue , 50);
    denque(&queue );
    denque(&queue );
    peek(&queue);
    return 0 ; 
}

bool isEmpty(struct Queue* queue ){ 
    return queue->front == NULL ;
}

bool isFull(struct Queue* queue){ 
    return queue->count == queue->cap ; 
}

struct Node* createNode(struct Queue* queue , int data){ 
    struct Node* newNode = (struct Node*)(malloc(sizeof(struct Node)));
    newNode->data = data ; 
    newNode->next = NULL ; 
    (queue->count)++ ; 
    return newNode; 
}

void enque(struct Queue* queue , int data){ 
    if(isFull(queue)){ 
        printf("queue is full\n"); 
        return ; 
    }
    struct Node *newNode = createNode(queue , data);
    if(isEmpty(queue)){ 
        queue->front = newNode ; 
        queue->rear = newNode ; 
        return ; 
    }
    (queue -> rear )->next = newNode ;
    queue->rear = newNode;
    return ; 
}

int denque(struct Queue* queue ){ 
    if(isEmpty(queue)){ 
       printf("Queue is empty\n");
        return  -1 ; 
    }

    struct Node* toDel = queue->front ;
    queue->front = (queue->front)->next ; 

    if (queue->front == NULL) {
            queue->rear = NULL;
        }
    
    int delData = toDel->data ; 
    free(toDel); 
    toDel = NULL ; 
    (queue->count)--;
    
    return delData ; 
}

void peek(struct Queue* queue ){ 
    if(isEmpty(queue)){ 
       printf("Queue is empty\n");
        return ; 
    }
    printf("%d" ,(queue->front)->data);
}