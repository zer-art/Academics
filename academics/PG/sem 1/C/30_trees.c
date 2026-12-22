#include <stdio.h> 
#include <stdlib.h>
#include <stdbool.h>
#define MAX 100 

struct Node { 
  int data ; 
  struct Node *left ; 
  struct Node *right ;
};

struct  Queue{ 
    int items[MAX] ;
    int front ; 
    int rear ; 
};

void initQ(struct Queue *q){ 
    q->front = -1 ; 
    q->rear = -1 ;    
}

bool isfull(struct Queue *q){ 
    return q-> rear == MAX -1  ; 
}
bool isEmpty(struct Queue *q){ 
    return q-> rear == q-> front ; 
}

void addItem(int data , struct Queue *q){ 
    if(isfull(q)){ 
        printf("q is full") ; 
        return ; 
    }
    if(isEmpty(q)){ 
        q-> front +=1 ; 
    }
    q->rear +=1 ; 
    q->items[q->rear] = data ; 
}

int removeItem(struct Queue *q){ 
    if(isEmpty(q)){ 
        printf("q is empty ") ;
        return -1 ; 
    }
    int temp = q->items[q->rear] ; 
    q-> rear -= 1 ; 
    return temp ; 
}

int idx = 0 ; 

struct Node* createNode(int val){ 
    struct Node *newNode = (struct Node *)malloc(sizeof(struct Node)) ;
    newNode->data = val ; 
    newNode->left = NULL ; 
    newNode->right = NULL ; 

    return newNode ; 
}

struct Node* treeBuilder(int nodes[]){ 
    // 1. Read the current value and THEN increment the index
    int val = nodes[idx];
    idx++; 

    // 2. Base case: If the value is -1, return NULL to stop this branch
    if (val == -1) {
        return NULL;
    }

    // 3. Build the tree recursively
    struct Node *newNode = createNode(val); 
    newNode->left = treeBuilder(nodes);
    newNode->right = treeBuilder(nodes);
    
    return newNode; 
}


void BFS(struct Node * root , int len ){ 
    struct Queue q ; 
    initQ(&q) ;

    int track[len] ;
    for(int i = 0 ; i < len ; i ++){
        track[i] = -1 ; 
    }

    track[root->data] = 0 ; 
    addItem(root->data,&q);
    

}


int main(void){ 
    int nodes[] = {1, 2, -1, -1, 3, -1, -1};
    struct Node* root =  treeBuilder(nodes); 
    
}