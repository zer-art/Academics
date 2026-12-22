package DSA;
/* Works on FIFO principle
Method Name | operation in  Queqe
Add         |   Enque
Remove      |   Denqueue
Peek        |   Front

Deque --> Double ended queqe
Front --> the index first element 
Rear  --> the index last element 


Array is usually not prefered due to its constrait of 
fixed size  
and increase complexity for removeing the elemet and peeking the element 


operation   |  IN Ideal Queue  |  Array |
add         |       O(1)       |  O(1)  |
remove      |       O(1)       |  O(n)  |
peek        |       O(1)       |  O(n)  |


 */

public class QueqeArray {

    static class Queqe {
        static int arr[];
        static int size;
        static int front = 0;
        static int rear = -1;

        public Queqe(int size) {
            arr = new int[size];
            this.size = size;
        }

        public static boolean isEmpty() {
            return rear == -1;
        }

        public static void add(int data) {
            if (rear == size - 1) {
                System.out.println("NO more elements can be stored");
                return;
            }
            rear++; // increase by one first cause it was intially pointing towards the last element
                    // but we want the next empty place to add the element
            arr[rear] = data;

        }

        // Denqueqe
        public static int remove() {
            if (isEmpty()) {
                System.out.println("empty Queqe");
                return -1;
            }
            int f = arr[front];
            int i = front;
            while (i != rear) {
                arr[i] = arr[i + 1];
                i++;
            }
            rear--;
            return f;
        }

        public static int peek() {
            if (isEmpty()) {
                System.out.println("empty Queqe");
                return -1;
            }
            return arr[front];
        }
    }

    public static void main(String[] args) {
        Queqe q = new Queqe(5);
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