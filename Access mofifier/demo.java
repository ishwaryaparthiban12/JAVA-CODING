// Access modifier->controls of the visibility and accessbility of cclassses,variables,methods and cconstructors.
// Types1.public ->accessible everywhere
// private ->accessible only within the same class cannot be acccessible outside the class
// protected->accessible within same classs,within same package,from sub class.?
// default->(no keywords)->accessible only within the same package,alsso called by package



// Example1:default access modifier
// class P1{
//     int m=2678;
// }
// class demo{
//     public static void main(String[] args) {
//         P1 answer=new P1();
//         System.out.println(answer.m);
//     }
// }
// -------------------------------------------------------------------------------------------------------------
// Example 2:method pass
// class method{
//     void show(){
//         System.out.println("default method");
//     }
// }
// class demo{
//     public static void main(String[] args) {
//         method answer=new method();
//         answer.show();
//     }
// }
// ----------------------------------------------------------------------------------------------------------------
// Example3:public 
// class examplePublic{
//     public double x=102.25;
// }
// class demo{
//     public static void main(String[] args) {
//         System.out.println(new examplePublic().x);
//     }
// }
// ---------------------------------------------------------------------------------------------------------
// Example4:using 2 files(public)
// public class demo{
//     String fName="IShwarya";
//     String lName="Parthiban";
//     int age=28;
//     double salary=45000.50;
// }
// ----------------------------------------------------------------------------------------------------------
// Example 5:using 2 files(private)
// public class demo{
//     private String fName="IShwarya";
//     private  String lName="Parthiban";
//     private  int age=28;
//     private  double salary=45000.50;
// }
// ------------------------------------------------------------------------------------------------------
// Example6:private 
// class examplePrivate{
//     private String name="pranitha";
//     private double salary=100000.50;
//     public void show(){
//         System.out.println(name);
//         System.out.println(salary);
//     }
// }
// class demo{
//     public static void main(String[] args) {
//         new examplePrivate().show();
//     }
// }
// -----------------------------------------------------------------------------------------------------------
// Example 7:protected
// class exampleProtected{
//     protected int age=28;
// }
// class demo extends exampleProtected{
//     public static void main(String[] args) {
//         demo answer=new demo();
//         System.out.println(answer.age);
//     }
// }
// ---------------------------------------------------------------------------------------------------------------------------
//Example8:protected method(Inheritance)
// class Parent { 
//     protected void greet() { 
//         System.out.println("Hello from Parent (Protected method)"); 
//     } 
// } 
 
// class Child extends Parent { 
//     void call() { 
//         greet(); 
//         // accessible in subclass 
//     } 
// } 
// public class demo{ 
//     public static void main(String[] args) { 
//         Child c = new Child(); 
//         c.call(); 
//     } 
// }
// -------------------------------------------------------------------------------------------------------------------------





    
