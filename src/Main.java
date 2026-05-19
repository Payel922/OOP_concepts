//object oriented programming means to think programming as a class. objects are entitties of real world and class are the group of these entities.
//access specifier/modifiers set the rule of the accessing the object.
//get: to return the value.
//set: to modify the value.
//this : this keyword is used to refer to the currrent objects.


// four pillars of oops that is  encapsulation , inheritance, abstractions and poly morphism(multiple form);
//encapsulation: encapsulation is defined as the wrapping up of data and methods under a single unit . it also implements data hiding.

/* constructor is a special method which is invoked automatically at the time of object creations . constructors have the same name as class or stucture
constructor don't have a return type (not even void) constructor  are only called once at object creation. memory allocation happens when constructor is called.
java only create default constructor when there is no constructor in the class.

there are 3 types of constructors and they are
non-parameterized
parameterized
copy constructorn - to assign value of two different object to same value.

Destructor = it is automaitcally done by java garbage collector;
*/
/* shallow  and deep copy - shallow copy means to copy the reference of the value , changes will reflect and deep copy means to store a new value to new place
changes will not be reflected.
 */
/* inheritance is when properties and methods of base class are passed on to a derived class; */
/* polymorphism is of two types that is compile Time polymorphism ( method overloading ) runtime polymorphism (methos overriding)
 method overloading - multiple functions with the same name but different parameters
 method overriding = parent and child class both contains the same functions with a different definations.

 */

/* packages in java is a group of similar types of class, interfaces and subpackages. there is 2 types of packages one is inbuilt packages and the other is userdefined packages

Abstraction - hidding all the unnecessary details and showing only the important part to the user. abstract class , interfaces

abstract classes - cannot create an instance of abstract class
can have abstract/non-abstract methods
can have constructors
 */

/* interfaces is the blue print of the class
we use interface to apply multiple inheritance.
to achieve total abstraction;
all methods are  public ,abstract, and without implementation
used to achieve total abstractions
variable in the interface are final , public and static
* */

/* static keyword in java is used to share the same variable or method of a given class . if we want that for any object there will be same thing.
properties , functions , blocks , nested classes;
note- if we declare with static properties in the class we have to call with class not with object
 */

/* super keyword is udes to refer immediate parent class object
to access parent properties
to access parents functions
to access parents constructors
 */

//static keyword code
class Workers {
    String name;
    static String company = "amrest";
}


//interface
interface Chessplayer{
    void move();
}
interface  TennisPlayer{

}
class Player implements Chessplayer, TennisPlayer{
    public void move(){

    }
}
class Queen implements  Chessplayer {

    //as in abstract class method is by default public and abstract so we need to write public to match
    public void move(){
        System.out.println("up,down , left ,right , digonal");
    }
}
class Rook implements  Chessplayer {
    public void move(){
        System.out.println("up,down ");
    }
}
//abstract class
abstract class A {
    //there is no instance of abstract class there may or may not be abstract functions.\

    String color;
    void eat(){
        System.out.println("animal eats");

    }
    A(){
    this.color = "browm";
    }
    abstract  void walk();
}

class B extends A {
    void ChangeColor (){
        color = "dark brown";
    }
    void walk (){
        System.out.println("implementiong the abstract class functions");
    }
}
//method overloading- compiletime polymorphism
class Test{
    void Add(int num){
        System.out.println("The add number is "+ num);

    }
    void Add (int num , int num1){
        System.out.println("the number is "+(num+ num1));
    }
}
//method overriding - runtime polymorphism
class Test2 extends  Test {
    void  Add(int num){
        System.out.println("this is from the 2nd list"+ num);
    }
}

 class Pen {
    private String color;
    private int  penTips;
    String getColor (){//use as a GETTER  method as it get the value from the objects itself;
        return this.color;
    }
    void setColor(String newColor){
        color = newColor;

    }
    void setPenTips(int penTip){
       this. penTips = penTip;
    }

    public void set1() {
    }
}
class Student{
    String name;
    int age;
    int rooll_number;
    Student(String name, int age){
        //these is the constructor
        this. name = name ;
        this.age = age;
    }
    Student(Student s1){ //  shallow copy constructor
        this.name = s1.name;
        this.age = s1.age;

    }


    float percentage;
    void calcPercentage (int phy , int chem , int bio) {
        percentage = (phy + chem + bio) / 3;
        System.out.print(percentage);
    }
    BankAccount myBankAccount = new BankAccount();
//    myBankAccount.password; i cannot access these as the password is in private access modifiers;
}

class BankAccount{
    public  String Username;
    private String password;
    void setPassword(String newPassord){
        password = newPassord;
    }
    class Bank {
        String name;
        int Account;
        public Bank (String Name , int account){
            Name = this.name;
            account = this.Account;
        }
    }

}
class Animal {
     void Breathe(){
         System.out.println("the animal is breathing");
     }
}
//single level inheritance.
class Fish extends Animal {

 }

 class OOP{
    void main() {
    BankAccount payel = new BankAccount ();
    //calling instance of the class which is covered with another classj
   BankAccount.Bank newAccount = payel.new Bank("payel",11234);


        /*  Pen pen = new Pen(); // created a pen objected named pen;
        pen.setColor("blue");
        System.out.println(pen.getColor());
        pen.setPenTips(10);
             System.out.println(pen.penTips);
        BankAccount myAccount = new BankAccount();
        myAccount.Username = "payel";
        myAccount.password = "1111";
        */


    Student payel2 = new Student ("payel",21);
    Student payel3 = new Student(payel2);
    System.out.println(payel3.name);


    Fish elish = new Fish();
    elish.Breathe();

    Test test = new Test();
    test.Add(5);
    test.Add(5,10);


    Test2 test2 = new Test2();
    test2.Add(5);

    B b = new B();
    b.eat();
    b.ChangeColor();
    System.out.println(b.color);

    Workers w1 = new Workers();
    w1.name = "payel";
    System.out.println(w1.name + " "+ Workers.company);


    }

}
