/* #include <iostream> 
using namespace std ; 

class A { 
    static int count ; 
    public : 
        A(){ 
            count ++ ; 
        }

        static void showCount(){ 
            cout<< count << endl ; 
        }
}; 

int A::count= 0 ; 

int main(){ 
    A obj1, obj2 , obj3 ; 
    A::showCount() ; 
    return 0 ; 
} */

/* #include <iostream> 
using namespace std ; 


class A { 
    static int count ; 
    public : 
        A(){count++ ; }
        ~A(){count-- ; }

        static void showCount(){ 
            cout<< count <<endl ; 
        }
}; 

int A::count = 0 ; 

int main(){ 
    A o1 , o2 ; 
    { 
        A o3 ; 
        A::showCount() ;
    }
    A::showCount() ; 
    return 0 ; 
} */

/* #include <iostream> 
using namespace std ; 

class A{
    static int n ; 
    int m = 2 ; 
    public : 
        static void display(A obj){ 
            cout<< n << endl ;
            cout<< obj.m << endl ; 
        }
};

int A::n = 2 ; 

int main(){ 
    A ob1 ; 
    A::display(ob1) ; 
    return 0 ; 
} */

/* #include <iostream> 
using namespace std ; 

class A{ 
    int s = 2; 
    void print(int s ){ 
        cout<<"demo " <<  s  <<endl ; 
    }
    friend class B ; 
} ; 

class B{ 
    int a = 3 ; 
    void print(A obj){ 
        obj.print(a) ; 
    }
} ;
 */


/* #include <iostream> 
using namespace std ; 

class B ; 

class A{ 
    int a = 5 ; 
    friend void max (class A , class B ) ; 
} ; 
class B{ 
    int a = 4  ; 
    friend void max (class A , class B ) ; 
} ; 

void max(class A , class B ){ 
    A objA ; 
    B objB ; 
    if (objA.a > objB.a){ 
        cout<< objA.a  ; 
    }else { 
        cout<< objB.a  ; 
    }
}

int main(){ 
    A objA ; 
    B objB ; 
    max(objA , objB) ; 
    return 0 ; 
} ;  */



/* 
#include <iostream> 
using namespace std ; 

class A{ 
    int a ;
    public : 
    A(){ 
        a = 5 ; 
    }
    
    A(int a){ 
        this->a = a ; 
    }
    A(const A &obj){ 
        a = 81 ;
    }
    void display(){ 
        cout<< a << endl ; 
    }
}; 

int main(){ 
    A objA ; 
    A objB(10) ; 
    A objC(objB) ; 
    objA.display() ; 
    objB.display() ; 
    objC.display() ; 
    return 0 ; 
} */



/* #include <iostream>
using namespace std;

class Base {
public:
    Base()  { cout << "1. Base Constructor\n"; }
    ~Base() { cout << "4. Base Destructor\n"; }
};

class Derived : public Base {
public:
    Derived()  { cout << "2. Derived Constructor\n"; }
    ~Derived() { cout << "3. Derived Destructor\n"; }
};

int main() {
    Derived obj;
    return 0;
}
 */


/* #include <iostream> 
using namespace std ; 

class A{ 
    int sub; 
    public : 
        A(int s ){ 
            this->sub = s ; 
        }

        void operator++(){ 
           sub++ ;  
        }

        static void show(A obj){ 
            cout<< obj.sub << endl ; 
        }
}; 

int main(){ 
    A obj(5); 
    ++obj; 
    A::show(obj)  ; 
    return 0 ; 
} */


/* #include <iostream> 
using namespace std ; 

class A{ 
    public: 
        void display(){ 
            cout<< "out"<<endl ; 
        }
};
class B:public A{
    public : 
        void display(){ 
            cout<< "in" <<endl ; 
        }
};

int main(){ 
    B obj ; 
    obj.display() ; 
    obj.A::display() ; 
    return 0 ; 
} */




/* class A { 
    string name ; 
    int marks ; 
    public : 
        A(string name , int marks  ){ 
            this -> name = name ; 
            this -> marks = marks ; 
        }

        int compare ( A obj ){ 
            if ( obj.marks > marks ){ 
               return 1 ; 
            }   
            else{   
                return 0 ; 
            }
        }
}; 

int main(){ 
    A s1("karan" , 50 ) ; 
    A s2("pawan" , 100 ) ; 
    cout<< s2.compare(s1) ; 
    return 0 ; 
} */


#include <iostream> 
using namespace std; 

// virtual base  or abstract base class 
class base{
    public:  
        virtual void fn(){ cout<< " this is base" <<endl ; } 
};
class derived : base { 
    public: 
        void fn() override{ 
            cout<< "this is derived" ; 
        } 
}; 

int main(){ 
    derived d ; 
    d.fn() ; 
    return 0 ; 
}