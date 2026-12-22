/* Works on FIFO principle
Method Name | operation in  Queqe
Add         |   Enque
Remove      |   Denqueue
Peek        |   Front

Deque --> Double ended queqe
Front --> the index first element 
Rear  --> the index last element 


Array is usually not prefered due to its constrait of 
1 . fixed size  
2 . and increase complexity for removeing the elemet and peeking the element 

But array is good for cicular Queqe 

operation   |  IN Ideal Queue  | Circular Array |
add         |       O(1)       |    O(1)        |
remove      |       O(1)       |    O(1)        |
peek        |       O(1)       |    O(1)        |   

*/

public class CircularQueueArray {
    static class Circular {
        static int arr[];
        static int size;
        static int front = -1;
        static int rear = -1;
 
        public Circular(int size) {
            arr = new int[size];
            this.size = size;
        }

        // A circular queue is empty when rear is still -1.
        // This means no element has ever been inserted yet.
        public boolean isEmpty() {
            return rear == -1;
        }

        // Queue is full when the next index after rear wraps around to front.
        // Example: rear = 4, size = 5 => (rear + 1) % size = 0, which matches front.
        public static boolean isFull() {
            return (rear + 1) % size == front;
        }

        public void add(int data) {
            if (isFull()) {
                System.out.println("No more space");
                return;
            }
            if (front == -1) {
                // For the very first insertion, front must start at 0.
                // Otherwise, the first remove()/peek() operation would try to read arr[-1].
                front = 0;
            }
            // Move rear forward in a circular way and place the new data there.
            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        public int remove() {
            if (isEmpty()) {
                System.out.println("nothing to remove ");
                return -1;
            }

            int f = arr[front];

            if (front == rear) {
                // Removing the last element leaves the queue empty.
                // We reset both pointers to -1 so the next insertion starts fresh.
                front = -1;
                rear = -1;
            } else {
                // Advance front in a circular manner to the next element.
                front = (front + 1) % size;
            }
            return f;
        }

        public int peek() {
            if (isEmpty()) {
                System.out.println("nothing to see ");
                return -1;
            }
            return arr[front];
        }
    }

    public static void main(String[] args) {
        Circular q = new Circular(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(5);
        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }
    }

}