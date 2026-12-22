#include <iostream>
#include <string>
using namespace std; 

class teacher { 
public: 
    string name ; 
    string dept ;
    string subject ;
    double salary ; 
    teacher(string name , string dept , string subject , double salary){ 
        this->name = name ; 
        this->dept = dept ; 
        this->subject = subject ; 
        this->salary = salary ;      
    }
    
private: 
    void changeDept(string newdept){ 
        dept = newdept ; 
    }
    

};

int main(){ 
    teacher t1("pawan" , "senior" , "cs", 2800000) ; 
    
    cout<<"name = " << t1.name ;
    return 0 ; 
}