package AdvanceConcepts.OOPS;

// OOPS used to solve the real world senario by assuming everthing as obejects and there relations and behaviour among themselves 

// definig a blueprint of characterstics of a pen through class 
class Pen { // class name starts from capital letter
    // defining the characterstics of a pen
    String color;
    String type;

    // functions defined inside the class are known as the method of the class

    public void write() {
        System.out.println("writing something");
    }

    public void printColor() { // funtion name starts from small letter
        System.out.println(this.color);
        // this --> is keyword which tell which fuction is calling this object
    }

}

class Student {
    String name;
    int age;

    public void printInfo() {
        System.out.println(this.name);
        System.out.println(age);
    }

    Student() {
        /*
         * we do not need to define the constructor funtion as it was default but we can
         * if we want to customize it
         * Student() --> is a special constructor function they didnt have return type
         * (constuctor function have 3 types :
         * 1 . non parametarized constructor --> having no parameters
         * 2 . parametarized constructor --> having parameters
         * 3 . copy constructor --> can only be deifned by user in java and if we are
         * defining the copy constructor then we also need to to defne the default
         * constructor also
         * )
         * and the constructor must have the same name as the class
         * 
         * System.out.println("Constructor called ");
         */
    }

    /*
     * Student(String name , int age){ // parameterized constructor
     * this.name = name ;// this.name --> is the object name (Class Student {String
     * name ; }) that we defined in the class and "= name" --> is the method
     * parameter
     * this.age = age ; // this.age --> is the object name (Class Student {String
     * name ; }) that we defined in the class and "= age" --> is the method
     * parameter
     * }
     */

    // copy constructor
    Student(Student s2) {
        this.name = s2.name;
        this.age = s2.age;
    }
}

// every file have a public class and our main function also comes only inside
// the public class
// also we use the blueprints(classes) as objects inside this main class
public class OOPs {
    public static void main(String[] args) {
        /*
         * Pen Pen1 = new Pen(); // we created the Pen1 as the object od pen
         * Pen1.color = "blue"; // we can access the properties of a object using "."
         * Pen1.type = "gel";
         * 
         * Pen1.write();// we can access the methods of a object using "."
         * 
         * Pen Pen2 = new Pen();
         * Pen2.color = "black";
         * Pen2.type = "ball";
         * 
         * Pen1.printColor();
         * Pen2.printColor();
         */

        Student s1 = new Student(); // new --> allocate a space for object in heap memory
        s1.name = "pawan";
        s1.age = 20;
        s1.printInfo();

        // Student s1 = new Student("pawan", 20); --> parameterized constructor

        // copy constructor --> copy the object properties and behaviour
        Student s2 = new Student(s1);
        s2.printInfo();
    }
}
