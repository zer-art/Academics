import java.util.ArrayList;
import java.util.LinkedList;

/* 
Building it from scratch 
We generally consider the average Time complexity for searching which is O(lambda) or O(1) or constant  but there is a possiblity of worst case when all hashed node are in a single bucket index on that scenario  the complexity will be O(N)
*/
public class HashMapImplementaion {
    // CORE CONCEPT: Build HashMap from scratch using array of LinkedLists
    /*
     * IMPLEMENTATION APPROACH:
     * - Array index called "bucket" stores references to LinkedLists
     * - Hash function maps keys to bucket indices (0 to N-1)
     * - Collisions handled by storing multiple entries in same bucket's LinkedList
     * 
     * LOAD FACTOR & REHASHING:
     * - Load Factor λ = n/N (total nodes / total buckets)
     * - When λ > threshold (e.g., 2.0), resize array to N*2 (rehashing)
     * - Rehashing redistributes all entries to new buckets using updated hash
     * function
     */

    static class Hashmap<K, V> {
        // NOTE: Generic type parameters K,V are UPPERCASE by Java convention
        private class Node {
            // STRUCTURE: Each Node stores key-value pair to handle collisions in LinkedList
            K key;
            V value;

            Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n; // COUNTER: Total number of key-value pairs stored
        private int N; // CAPACITY: Total number of buckets in array
        private LinkedList<Node> buckets[]; // STORAGE: Array where each index holds a LinkedList (bucket)

        @SuppressWarnings("unchecked") // Suppress Java generics warning
        // NOTE: Creating generic array type - Java doesn't support new
        // LinkedList<Node>[]
        // so we create raw type then cast
        public Hashmap() {
            this.N = 4; // INITIAL: Start with 4 buckets
            this.buckets = new LinkedList[N];
            for (int i = 0; i < N; i++) {
                this.buckets[i] = new LinkedList<>(); // INIT: Create empty LinkedList at each bucket index
            }
        }

        // HASH FUNCTION: Convert any key object to a valid bucket index
        private int hashFunction(K key) {
            // STEP 1: Get hashCode() from key object (works for any Object type)
            int bi = key.hashCode();
            // STEP 2: Take absolute value to convert negative hashcodes to positive
            // STEP 3: Use modulo N to map to valid bucket range [0, N-1]
            return Math.abs(bi) % N;
        }

        // COLLISION RESOLUTION: Search LinkedList within bucket for a given key
        // Returns: index position in LinkedList if found, -1 if not found
        private int seachInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi]; // Get LinkedList from bucket
            int di = 0; // di = data index (position within LinkedList)
            while (di < ll.size()) {
                if (ll.get(di).key == key) {
                    return di; // Found key at this position
                } else {
                    di++;
                }
            }
            // NOTE: return -1 MUST be outside loop - searches entire LinkedList before
            // returning "not found"
            return -1;
        }
        
        @SuppressWarnings("unchecked") // Suppress Java generics warning
        // REHASHING: When load factor exceeds threshold, expand bucket capacity
        // This redistributes all entries to new buckets using updated hash function
        private void rehashing() {
            LinkedList<Node> oldBuckets[] = buckets; // Store reference to old array
            N = N * 2; // DOUBLE the bucket count
            buckets = new LinkedList[N]; // Create new larger array

            for (int i = 0; i < N; i++) {
                buckets[i] = new LinkedList<>(); // Initialize new buckets
            }

            // NOTE: N must be updated BEFORE rehashing entries - hashFunction relies on N
            // Rehash all old entries: recompute hash for each, place in new bucket
            for (int i = 0; i < oldBuckets.length; i++) {
                LinkedList<Node> ll = oldBuckets[i];
                for (int j = 0; j < ll.size(); j++) {
                    // NOTE: Loop variable is j (not i) to iterate through LinkedList elements
                    Node node = ll.get(j);
                    put(node.key, node.value); // Re-insert with new N value
                }
            }
        }

        // PUT: Insert or update a key-value pair
        public void put(K key, V value) {
            // STEP 1: Find bucket index using hash function
            int bi = hashFunction(key);
            // STEP 2: Search for key within that bucket's LinkedList
            int di = seachInLL(key, bi);

            if (di == -1) {
                // KEY NOT FOUND: Add new Node to LinkedList 
                buckets[bi].add(new Node(key, value));
                n++; // Increment node counter
            } else {
                // KEY EXISTS: Update existing value
                Node data = buckets[bi].get(di);
                data.value = value;
            }

            // CHECK LOAD FACTOR: If λ > threshold, trigger rehashing
            double lambda = (double) n / N;
            if (lambda > 2.0) {
                rehashing(); // Expand capacity
            }
        }

        public V get(K key){ 
            int bi = hashFunction(key) ; 
            int di =  seachInLL(key, bi) ;
            if (di != -1 ){ 
                return  buckets[bi].get(di).value ;    
            }
            return null ; 
        }
        public boolean containsKey(K key){ 
            int bi = hashFunction(key) ; 
            int di =  seachInLL(key, bi) ;
            if (di != -1 ){ 
                return  true ;    
            }
            return false ; 
        }
        public void remove(K key){
            int bi = hashFunction(key); 
            int di = seachInLL(key, bi);
            if(di != -1){ 
                System.out.println("removed key and value : " +  buckets[bi].get(di).key +" -> " +buckets[bi].get(di).value); 
                buckets[bi].remove(di);
                return ;     
            }
        }
        public boolean isEmpty(){ 
            return n==0 ;
        }

        public ArrayList<K> keySet(){ 
            ArrayList<K> keySet = new ArrayList<>();
           for(int i = 0 ; i < N ; i++){ 
               for (int j = 0 ; j < buckets[i].size() ; j++){ 
                   keySet.add(buckets[i].get(j).key) ;
               }
           }
           return keySet ; 
        }

    }


    public static void main(String[] args) {
        // USAGE: Access static inner Hashmap class directly from HashMapImplementaion
        HashMapImplementaion.Hashmap<String, Integer> map = new HashMapImplementaion.Hashmap<>(); 
        map.put("apple", 13);
        map.put("mango", 21);
        map.put("banana", 3);
        System.out.println(map.containsKey("apple"));
        System.out.println(map.get("apple")); 

        map.remove("banana");
        System.out.println(map.get("banana")); 
        System.out.println(map.keySet());
    }
}