// Abstraction->processs of hiding implementation details and showing only essential features
// Exampple1:Abstract method
// abstract class example{
//     abstract void show();
// }
// class main extends example{
//     void show(){
//         System.out.println("Abstract method implementation");
//     }
// public static void main (String[] args){
//     new main().show();
//     }
// }
// -------------------------------------------------------------------------------------------------
// Example2:normal and abstract method
// abstract class normal{
//     // abstract method
//     abstract void display();
//     // normal method
//     void message(){
//         System.out.println("Normal Method Implementation");
//     }
// }
// class main extends normal{
//     void display(){
//         System.out.println("Abstract Method Implementation");
//     }
//     public static void main(String[] args) {
//         main result=new main();
//         result.display();
//         result.message();
//     }
// }
// -----------------------------------------------------------------------------------------------
// Example3:constructor
// abstract class exampleConstructor{
//     exampleConstructor(){
//         System.out.println("Abstract class constructor");
//     }
//     abstract void test();
// }
// class main extends exampleConstructor{
//     void test(){
//         System.out.println("Test Method");
//     }
//  public static void main(String[]args){
//         new main().test();
//     }
// }
// -----------------------------------------------------------------------
// Example4:n number of abstract class added
// abstract class example{
//     abstract void x1();
//     abstract void x2();
//     abstract void x3();
// }
// class main extends example{
//     void x1(){
//         System.out.println("x1 Implemented");
//     }
//     void x2(){
//         System.out.println("x2 Implemented");
//     }
//     void x3(){
//         System.out.println("x3 Implemented");
//     }
//     public static void main(String[] args) {
//         new main().x1();
//         new main().x2();
//         new main().x3();
//     }
// }
// -----------------------------------------------------------------------------------------------------------
// Example 5:Inheritance
// abstract class Animal{
//     abstract void show();
// }
// class Cow extends Animal{
//     void show(){
//         System.out.println("Cow make sound like Maaa");
//     }
// }
// class main{
//     public static void main(String[] args) {
//         Animal result=new Cow();
//         result.show();
//     }
// }
// -----------------------------------------------------------------------------------------------------------
// Example6:Bank example
abstract class BankAccount { 
    // abstract method
    abstract void deposit(double amount); 
    abstract void withdraw(double amount); 
    // normal method
    void showMessage() { 
        System.out.println("Welcome to Online Banking"); 
    } 
} 
 
class savingsaccount extends BankAccount { 
    double balance = 5050.75; 
   
    void deposit(double amount) { 
        balance += amount; 
        System.out.println("Deposited: " + amount); 
    } 
 
    void withdraw(double amount) { 
        balance -= amount; 
        System.out.println("Withdrawn: " + amount); 
    } 
 
    void showBalance() { 
        System.out.println("Current Balance: " + balance); 
    }
} 
 
public class main { 
    public static void main(String[] args) { 
        savingsaccount  result = new savingsaccount(); 
        result.showMessage(); 
        result.deposit(10000); 
        result.withdraw(5500); 
        result.showBalance(); 
    } 
} 
    

