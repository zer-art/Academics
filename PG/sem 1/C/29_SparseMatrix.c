#include <stdio.h> 
#include <stdlib.h> 


struct trip{ 
    int row ;
    int col ; 
    int nonZeroVal ; 
} ; 

struct trip* createTriplet(int cols , int rows , int matrix [cols][rows]) {
    // get count of non zeros 
    int countOfNonZeros = 0 ; 
    for ( int i = 0 ; i < rows ; i++){ 
        for(int j = 0 ; j < cols ; j++){ 
            if(matrix [i][j] != 0 ){ 
                countOfNonZeros++ ; 
            }
        }
    }

    // allocate space 
    // Conventionally, the 0th index stores the matrix metadata (rows, cols, total non-zeros)
    // thats why we add a 1 to the count 
    // here we are creating a linear series of trips strunctures and the triplet is pointing toward it 
    struct trip* triplet = ( struct trip*)malloc((countOfNonZeros+1) * sizeof(struct trip*)) ; 

    triplet[0].row = rows ; 
    triplet[0].col = cols ; 
    triplet[0].nonZeroVal = countOfNonZeros ; 

    int k = 1 ; 
    for( int i = 0 ;  i < rows ; i ++ ){ 
        for ( int j = 0  ; j < cols ; j++){ 
            if(matrix [i][j] != 0 ){ 
                triplet[k].row = i;
                triplet[k].col = j ; 
                triplet[k].nonZeroVal =  matrix [i][j] ; 
                k++ ; 
            }
        }
    }

    return triplet ; 
}

void transposeTriplet(struct trip* triplet ){ 
    int len = triplet[0].nonZeroVal ; 
    
    for(int i = 0 ; i <= (len +1 ) ;i++){ 
        int temp = triplet[i].col; 
        triplet[i].col = triplet[i].row ; 
        triplet[i].row = temp ; 
    }

    for (int i = 1; i < len; i++) {
            for (int j = 1; j <= len - i; j++) {
                // Sort criteria: primary by row, secondary by col
                if ((triplet[j].row > triplet[j+1].row) || 
                    (triplet[j].row == triplet[j+1].row && triplet[j].col > triplet[j+1].col)) {
                    
                    // Swap the entire structure
                    struct trip tempTrip = triplet[j];
                    triplet[j] = triplet[j+1];
                    triplet[j+1] = tempTrip;
                }
            }
        }

    
}


void fastTranspose(struct trip *triplet , struct trip *result ){ 

    result[0].row = triplet[0].col;
    result[0].col = triplet[0].row;
    result[0].nonZeroVal = triplet[0].nonZeroVal ;
        
    int tcm  [triplet[0].col] ; 
    for(int i = 0; i <  triplet[0].nonZeroVal; i++) {
            tcm[i] = 0; // VLAs cannot be initialized with = {0} in C, so we loop
        }
    for(int i = 1  ; i <= triplet[0].nonZeroVal ; i++ ){ 
        int col = triplet[i].col - 1; 
        tcm[col] ++ ; 
    }

    int im [triplet[0].nonZeroVal] ; 
    im[0] = 1 ; 
    for ( int i = 1 ; i <=triplet[0].nonZeroVal ; i++ ){ 
        im[i] =  im[i-1] + tcm[i-1] ;  
    }

    for (int i = 1; i <= triplet[0].nonZeroVal; i++) {
            int col = triplet[i].col;
            int dest = im[col]++; // Get the target index and increment for the next match in this column
            
            result[dest].row = triplet[i].col;
            result[dest].col = triplet[i].row;
            result[dest].nonZeroVal = triplet[i].nonZeroVal; // Assuming your struct has a 'value' member
    }
}


int main(void){ 
    int matrix[3][3] = {
            {1, 0, 3},
            {0, 5, 0},
            {7, 0, 9}
        };
    
    // printf("%d" , matrix[0][0]) ; 
    
    int cols = sizeof(matrix[0])/sizeof(matrix[0][0]) ; 
    int rows = sizeof(matrix)/sizeof(matrix[0]) ; 
    
    struct trip* triplet= createTriplet(cols , rows , matrix ); 
    

    // printing the triplet 
    int totalElems = triplet[0].nonZeroVal ; 
    
    for (int i = 0 ; i <= totalElems ; i++){ 
        printf("%d\t%d\t%d\n" , triplet[i].row  ,triplet[i].col ,  triplet[i].nonZeroVal ) ; 
    }
}


