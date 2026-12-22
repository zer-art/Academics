package AdvanceConcepts.OOPS;

class StudentPoly {// cant have the same classes inside a single packeage 
    String name;
    int age;

    // we can create multiple functions with the same name this is known as function overloading  
    
    /* rules to implement this --> must have a differenting factor 
     1. either there return type or parameter type should be different
     2.  might have the differnt paramereter 
     */

    public void printInfo(String name) {
        System.out.println(name);

    }

    public void printInfo(int age) {
        System.out.println(age);

    }

    public void printInfo(String name, int age) {
        System.out.println(name + " " + age);

    }

}

public class Polymorphism {
    /*
     * Polymorphism have two types :
     * 1. function overloading --> compile time polymorphism --> we get the errors when we are compiling the code 
     * 2. function overwriting --> runtime polymorphism --> we get the errors when we are running the code (hard to identify and more dangerous )
     */

    // compile time polymorphism --> create different function with same name

    public static void main(String[] args) {
        StudentPoly s1 = new StudentPoly();
        s1.name = "pawan";
        s1.age = 20;

        // java will automatically detect the function we want to use by checking the
        // parameters we are passing in the function

        s1.printInfo(s1.name);
        s1.printInfo(s1.age);
        s1.printInfo(s1.name, s1.age);

    }
}
