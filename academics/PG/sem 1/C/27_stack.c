#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>

// 1. Node structure (unchanged)
struct Node { 
    int data ; 
    struct Node* next ; 
}; 

// 2. NEW: Group all your stack state into one structure
struct Stack {
    struct Node* head;
    int count;
    int cap;
};

// 3. Functions now take a pointer to the Stack as an argument
bool isEmpty(struct Stack* stack) { 
    return stack->head == NULL ; 
}

bool isFull(struct Stack* stack) { 
    return stack->count == stack->cap ; 
}

// createNode is a helper, it doesn't need to touch the stack's count
struct Node* createNode(int data) { 
    struct Node* newNode = (struct Node*)malloc(sizeof(struct Node)) ; 
    newNode->next = NULL ; 
    return newNode; 
}

void push(struct Stack* stack, int data) { 
    if(isFull(stack)) { 
        printf("stack is full");
        return ;
    }
    
    struct Node *newNode = createNode(data); 
    
    // We increment count here instead of createNode
    stack->count++;
    
    if(isEmpty(stack)) { 
        stack->head = newNode ; 
        return ; 
    }
    newNode->next = stack->head ;
    stack->head = newNode ; 
    return ; 
}

int pop(struct Stack* stack) { 
    if (isEmpty(stack)) { 
        printf("Stack is Empty ") ; 
        return -1 ; 
    }
    
    // Your exact incomplete logic from the original code
    stack->head = stack->head->next ;
    
    // Note: To be fully correct, you would decrement stack->count here 
    // and free the removed node's memory.
}

void peek(struct Stack* stack) { 
    if(isEmpty(stack)) { 
        printf("Stack is Empty ") ; 
        return ; 
    }
    printf("%d" , stack->head->data); 
}

int main() { 
    // 4. Declare the stack in main and initialize it
    struct Stack myStack;
    myStack.head = NULL;
    myStack.count = 0;
    
    printf("enter capacity: ") ; 
    scanf("%d" , &myStack.cap);
    
    // 5. Pass the stack by reference to your functions
    push(&myStack, 10);
    push(&myStack, 20);
    peek(&myStack);
    
    return 0 ; 
}