package AdvanceConcepts.OOPS;

/* Type 1 : basic abstraction eg -->


// here defining animal class as abstract means that this is a blueprint cause its concept(blueprint) the actutal animals are the horse and chicken
abstract class  Animals {
    // we can define properties and methods as abstract that we want to exists in all derived classes but it is also a abstract method cause it does not have any use in this blueprint class so we dont need to write its implements 
    abstract public void walk ();
    
} 

class Horse extends Animals { 
    public void walk(){ 
        System.out.println("walks on 4 legs");
    }

}
class Chicken extends Animals { 
    public void walk(){ 
        System.out.println("walks on 2  legs");
    }
    
}

*/

/* 
// Type 2 : Interfaces -->

interface Animals {
    int eyes = 2 ;// this will be same all derived or sub class cant be change once declared by default 
    void walk(); // no need to write 
}

interface herbivores {
    
}

class Horse implements Animals,herbivores { 

    // multiple inheritance possible through interface a single derived class can in implements multiple intefaces 

    public void walk(){ 
        System.out.println("walks on 4 legs");
    }
}

*/

/*
// Static in abstraction: use it for data or behavior that should be shared by all objects.

class StudentSchool {
    String name;
    static String schoolName;

    static void printSchoolName() {
        System.out.println(schoolName);
    }
}

// Example:
// StudentSchool.schoolName = "ABC School";
// StudentSchool.printSchoolName();
// StudentSchool s1 = new StudentSchool();
// s1.name = "John";
// System.out.println(s1.name + " studies in " + StudentSchool.schoolName);
*/

public class Abstraction {
    /*
     * Abstaraction implements the concept of showing only the data is neccesary to the user
        > there are two types of abstraction :
            * basic abstraction
            * Pure abstraction (intefaces) --> in C++ this is another concept like other 4
            but in java it is a type of abstraction where we use interfaces to implement
     * pure abstraction

     * // Type 1 : basic abstraction
     
     * abstract --> its english meaning is a concept (blueprint) that we think its exists and true but its not in reality so we can say that it is a concept or idea that we think its true but its not in reality
     * abstract class --> it is a class that we can define as a blueprint for other classes
     * abstract method --> it is a method that we can define in the abstract class but we dont have to implement it in the abstract class cause it is a blueprint so we can implement it in the derived classes
     * abstract class can have both abstract and non-abstract methods
     * It can also have final methods which will be going to be same for all subclasses like if there is a base class (herbivores) and it have a functioneat then all the subclasses having the eat method will have the same values as all hervivores going to eat plants so instead of declaring it in all subclasses we can set it as the final method in the base class
     * final method can t be changed
    
     * // Type 2 : interfaces
     
     * Interfaces cant have constructors
     * we cant write the method implementation inside the interfaces
     * basically we can only define the things in this
     * Instead of extending we implements the base class in interfaces
     * all the properties/variables/data are by default public , static and final in
     * the interfaces
     * all the methods or functions are public and abstract by default
     */

    /*
     * // Static members in abstraction
    
     * static means "belongs to the class", not to one object.
     * Use it when the same value or action should be shared by every object.
     * A static method can be called with the class name and does not need an
     * object.
     * It cannot use object-specific data directly because it has no this.
     * It takes the memory only once when the class is loaded, not every time an object is created.
     *  we use it for utility or helper methods that don't need any object state.

     Example: all students can share one school name.
     * StudentSchool.schoolName = "ABC School";
     * StudentSchool.printSchoolName();
    
     * Main points:
     1. static variable -> shared by all objects
     2. static method -> called using the class name
     3. static block -> runs once when the class loads
     4. static nested class -> belongs to the outer class
     
     public static void main(String[] args) {
     StudentSchool.schoolName = "ABC School"; // we can access the static variable without creating the object of the class
     StudentSchool s1 = new StudentSchool();
     s1.name = "John";
     // Even without defining school name in the object we can use that
     System.out.println(s1.name + " studies in " + StudentSchool.schoolName);
     }
     
     */

}
