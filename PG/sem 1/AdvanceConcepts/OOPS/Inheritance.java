package AdvanceConcepts.OOPS;

// parent or base class
class Shape{ 
    String color ;

    public void area() {
        System.out.println("displays area ");      
    }

}

// child or sub class
class Triangle extends Shape{ 
    // inherit the Shape class and its properties hence it already have the color property 
    public void area( int l , int h ){ 
        System.out.println(1/2*l*h);
    }
}

// now there is two classes who inherits base class ( triangle and circle ) this is known as hirerachical inheritence 
class Circle extends Shape  {
    public void area (int r ) { 
        double area = 3.14*(r^2) ;
        System.out.println(area);
    }

    
}

class EquilateralTriangle extends Triangle {
    public void area( int l , int h ){
        System.out.println(1/2*l*h);
    }
}

public class Inheritance {
    /* 
    Taking all the porperties of a class into another class by inheritiig a class
    Inheritance have 4 types in java :
        1. single level inheritance : base class --> derived class
        2. multi level inheritance : base class --> derived class --> derived class (multilevel)
        3. hirerarchical inheritance : base class --> multiple derived class (single base class have multiple derived clases)
        4. Hybrid inheritence --> combination of above 3 types on inheritance 
        5 .Multiple inheritence --> only posible using interfaces 
        multiple base class single derived class
    */
    public static void main(String[] args) {
        Triangle tri = new Triangle();
        tri.color = "red" ;
         
    }

}
