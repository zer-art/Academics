package AdvanceConcepts;

public class QuickSort {
    // time complexity : 
    /* worst case --> n^2
        *** Worst case occurs when pivot is always the smallest or the largest element. Takes less memory than merge sort and its rare to have the worst case 
       average case --> nlong(n)
     */
    public static int partition(int arr[] , int low , int high) { // return the index of pivot 
        int pivot = arr[high] ;
        int i = low -1 ;  
        // first we are assuming that there is no smaller element then pivot in the subarray 
        // track how many elements smaller than pivot elment will come
        
        for (int j = low ; j <high ; j++){ // ran a loop for the subarray 
             if(arr[j]<pivot){ // if we get any elem smaller than our pivot 
                i++; // increase the space by one 
                // Moves forward one by one through the array, looking at every single element to see if it is smaller than the pivot (if(arr[j] < pivot))
                // swap --> the smaller 
                int temp = arr[i];
                arr[i] = arr[j];
                arr [j] = temp ;
                /*
                Let's look at an array segment: [8, 2, 9, ... ] with a pivot of 5.
                Assume i is currently pointing at the beginning.
                j looks at 8: 8 < 5 is False. The if statement skips. i does not move.
                j looks at 2: 2 < 5 is True! The if statement triggers.
                i++: The boundary grows by 1 space.
                Swap: The code swaps arr[i] (which currently holds the 8) with arr[j] (which holds the 2).
                Result: The array becomes [2, 8, 9, ... ]. */ 

             }
        }
        i++; // create space for pivot 
        // swap element at i with the pivot 
        int temp = arr[i] ;
        arr[i] = pivot ;
        arr[high] = temp ; 
        return i ;
 
    }

    public static void quickSort (int arr[] , int low , int high) {
        if(low < high){ // (first elem of sub array < last elem of subarray)--> A single element is already sorted, so the code skips the if block and stops recursing. 
            int pivotidx = partition(arr ,low , high);// get the pivot index 
            quickSort( arr , low , pivotidx -1 );
            quickSort( arr , pivotidx +1 , high );
        }
    }
    public static void main(String[] args) {
        int arr[] = {6, 3, 9, 5, 2, 8}; 
        int n = arr.length ;
        quickSort(arr, 0, n-1);// high --> last elment of array , low --> first element of array 
        for (int i = 0  ; i < n ; i++){
            System.out.print(arr[i]+ ",");
        }
        System.out.println();

    }
    
}
