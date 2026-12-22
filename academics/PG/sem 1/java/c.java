public class  c{ 
    static int count  = 0 ; 
    c(){ 
        count ++ ; 
    }
    void displayCount(){ 
        System.out.println(count) ; 
    }
    public static void main(String []args){ 
        c c1 = new c() ; 
        c c2 = new c() ; 

        c2.displayCount() ; 
    }
}