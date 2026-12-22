/* class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal ref;          // Base class reference

        ref = new Animal();  // Points to Animal object
        ref.sound();         // Calls Animal's sound()

        ref = new Dog();     // Upcasting: points to Dog object
        ref.sound();         // Calls Dog's overridden sound()

        ref = new Cat();     // Upcasting: points to Cat object
        ref.sound();         // Calls Cat's overridden sound()
    }
}
 */

/* abstract class Shape3D {
    // Abstract method (no body)
    abstract double volume();

    // Concrete method (has a body)
    void showType(String name) {
        System.out.print("Volume of " + name + ": ");
    }
}

class Cube extends Shape3D {
    double side;

    Cube(double s) {
        side = s;
    }

    @Override
    double volume() {
        return side * side * side;
    }
}

class Cuboid extends Shape3D {
    double length, width, height;

    Cuboid(double l, double w, double h) {
        length = l;
        width = w;
        height = h;
    }

    @Override
    double volume() {
        return length * width * height;
    }
}

public class Main {
    public static void main(String[] args) {
        Shape3D s;

        s = new Cube(3);
        s.showType("Cube");
        System.out.println(s.volume());    // Output: Volume of Cube: 27.0

        s = new Cuboid(2, 3, 4);
        s.showType("Cuboid");
        System.out.println(s.volume());    // Output: Volume of Cuboid: 24.0
    }
}
 */



/* public class Main{ 
    public static void main(String[] args){ 
        System.out.println("number of arguments"  + args.length ) ; 
        
        int a  =  Integer.parseInt(args[0]) ; 
        int b  =  Integer.parseInt(args[1]) ; 

        System.out.println(a+b) ; 
    }
} */

/*     
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Age{ 
    boolean checkAge(int age ) throws InvalidAgeException{ 
        if( age < 18 ){ 
            throw new InvalidAgeException ("invalid age ") ; 
        }
        return true ; 
    }
}

public class Main{ 
    public static void main(String[] args){ 
        Age a = new Age() ; 

        try{ 
            a.checkAge(15) ; 
        }catch (InvalidAgeException e){ 
            System.out.println(e.getMessage()) ;
        }finally{ 
            System.out.println("clean up ") ; 
        }

    }
} */

/* 
class MyThread extends Thread{ 
    @Override 
    public void run(){ 
        System.out.println("RUNNING") ; 
        try{ 
            Thread.sleep(2000) ; 
        }catch (InterruptedException e ){ 
                System.out.println(e) ; 
        }finally{ 
            System.out.println("executed ") ; 
        }
        
    }
   
}

public class Main{ 
    public static void main(String[] args) throws InterruptedException{ 
        MyThread t1 = new MyThread() ; // new 
        System.out.println(t1.getState() ) ;
        t1.start() ; // runnable 
        System.out.println(t1.getState() ) ;
        
        t1.join() ; 
        System.out.println(t1.getState() ) ;
    }
} */


/* abstract class A{ 
    void x(){}
}
class B extends A implements Runnable{
    B(){ 

    }
    B(int a){ 

    }
    B(B obj){ 

    }
    @Override 
    void x(){ 
        System.out.println("do nothing") ; 
    }
    @Override 
    public void run(){ 

    }
}
class Main{ 
    public static void main(String[] args){ 
        B b = new B() ; 
        b.run() ; 
    }
} 
 */

abstract class A { 
    A(){ 
        IO.println("this is a shape "); 
    }

    int sA(){ 
        return 0 ; 
    }
}

class B extends A{ 
    int side ; 
    B(int side){ 
        this.side = side ; 
    }
    @Override 
    int sA(){ 
        return side*side; 
    }
}
class C extends A { 
    int len ; 
    int breadth ; 
    C(int len , int b){ 
        this.len = len ; 
        breadth = b ; 
    }
    @Override 
    int sA(){ 
        return len*breadth; 
    }
}
class Main{ 
    void main(){ 
    A a = new B(2) ; 
    A b = new C(2,3) ; 
    
    if(a.sA() > b.sA()){ 
        IO.println( a.sA()) ; 
    }else{ 
        IO.println( b.sA()) ; 
    }

}

}
