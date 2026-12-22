#include <iostream> 
using namespace std;


class Student{ 
    private : 
        int marks ; 
        int rollNo ; 

    public : 
        void getData(){ 
            cout<< "enter Roll No " << endl ; 
            cin>> rollNo ; 
            cout<< "enter marks " ; 
            cin>> marks ; 
        }

        void display(){ 
            cout<< rollNo ; 
            cout<< marks ; 
        }

        Student compare(Student s ){ 
            if(this->marks >  s.marks){ 
                return *this ;    
            }
            return s ; 
        }
    
};

int main(){ 
    Student s1 ;
    s1.getData() ; 
    s1.display() ;
    Student s2 ;
    s2.getData() ;
    s2.display() ; 

    Student better ; 
    better = s1.compare(s2) ;
    
    return 0 ;    
}