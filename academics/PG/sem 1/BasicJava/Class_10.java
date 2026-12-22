import java.util.Scanner;

public class Class_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num : ");
        int input = sc.nextInt();
        /* 
        // --- TOP HALF ---
        for (int i = 1; i <= input; i++) { 
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= 2 * (input - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        // --- BOTTOM HALF (Fixed) ---
        // We start from 'input - 1' so the middle line doesn't repeat twice!
        for (int i = input - 1; i >= 1; i--) { 
            // Left stars: prints 'i' stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Spaces: uses the exact same formula
            for (int j = 1; j <= 2 * (input - i); j++) {
                System.out.print(" ");
            }
            // Right stars: prints 'i' stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        */
        /* 
        for ( int i = 1; i <=input ; i++){
            for ( int j = input - i ; j >= 1 ; j--){
            System.out.print(" ");
        }
        for ( int k = 1; k <=input ; k++){
            System.out.print("*");
        }
        System.out.println();
        }

        */
        
        /* 
        for ( int i = 1; i <=input ; i++){
            for ( int j = input - i ; j >= 1 ; j--){
            System.out.print(" ");
        }
        for (int j = 1 ; j <= i ; j++ ){
                System.out.print(i);
                System.out.print(" ");
                
        }
        System.out.println();
        }
        */ 
        
        /* 
        for ( int i = 1; i <=input ; i++){
            for ( int j = input - i ; j >= 1 ; j--){
            System.out.print(" ");
        }
        for (int j = i ; j >= 1 ; j-- ){
                System.out.print(j);    
        }
        for (int j = 2 ; j <= i ; j++ ){
                System.out.print(j);    
        }
        System.out.println();
        }

        */
        /*  important 
        for ( int i = 1; i <=input ; i++){
            for ( int j = input - i ; j >= 1 ; j--){
            System.out.print(" ");
        }
        for (int j = 1 ; j <= i ; j++ ){
                System.out.print("*");    
        }
        for (int j = 2 ; j <= i ; j++ ){
                System.out.print("*");    
        }
        
        System.out.println();
        }
        for ( int i = 1; i <=input ; i++){
            for ( int j = 1 ; j <= i ; j++){
            System.out.print(" ");
        }
        for (int j = input - i ; j >= 1 ; j-- ){
                System.out.print("*");    
        } 
        for (int j = input - (i+1) ; j >= 1 ; j-- ){
                System.out.print("*");    
        }        
        System.out.println();
        }
        */
        sc.close();
    }
}