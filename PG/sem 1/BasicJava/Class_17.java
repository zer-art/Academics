public class Class_17 {
    // sorting algorithum

    public static void printArray (int arr[]){
        for (int i = 0 ; i < arr.length ; i++){ 
            System.out.print(arr[i]);
        }
    }
    public static void main(String[] args) {
        int arr[] ={7,8,3,2,1};

        // buble sort 
         /* run n-1 loops and in each run find the largert one and place at end  */
         // time complexity n^2
        for (int i = 0; i < arr.length - 1; i++) {
            // arr.length - 1 - i prevents us from checking already sorted elements at the end
            for (int j = 0; j < arr.length - 1 - i; j++) {        
                // If the current element is greater than the next one, swap them
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        printArray(arr);

        System.out.println();

        // selection sort 
        // swap once per iteration 
        // time complexity n^2
        for (int i = 0 ; i < arr.length -1 ; i++){
            int spos = i; 
            for (int j = i+1 ; j < arr.length -1 ; j++){
                if (arr[j]<arr[spos]){ 
                    spos = j ;  
                }
            }
            int temp = arr[i];
            arr[i]= arr[spos] ;
            arr[spos] = temp ; 
        }
        printArray(arr);
        
        System.out.println();

        //Intertion sort 
        // partition into sorted and unsorted part 
        for (int i = 1 ; i < arr.length; i++){ 
            int current = arr[i];
            // sorted part 
            int j = i - 1 ;
            // iterate till the selected element of unsorted part is smaller 
            while (j >= 0 && current < arr[j]){
                // and also till then shift each elenent ahead to create a space  
                arr[j+1] = arr[j];
                j-- ;
            }
            //placement 
            arr[j+1] = current ; 
        }
        printArray(arr);
    }
}
