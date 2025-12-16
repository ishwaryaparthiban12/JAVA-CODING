// polymorphism ->one method name within many forms
// Type1.compile time polymorphism-(method overloading)->same name but different parameters in th same class

// Example1.
// class main{
//     int add(int a,int b){
//     return a+b;
//     }
//     int add(int a,int b,int c){
//     return a+b+c;
//     }

// public static void main(String[]args){
//     main answer= new main();
//     System.out.println(answer.add(30,60));
//     System.out.println(answer.add(65,55,45));
//     }
// }
// -----------------------------------------------------------------------------------------------------------------
// Example 2:
// class main{
//     void show(String p){
//         System.out.println("Name: "+p);
//     }
//     void show(int q){
//         System.out.println("Age: "+q);
//     }
//     public static void main(String[] args) {
//         main result=new main();
//         result.show("Ishwarya");
//         result.show(28);
//     }
// }
// ---------------------------------------------------------------------------------------------------
// Example3:
// class main{
//     double area(int r){
//         return 3.14*r*r;
//     }
//     int area(int l,int b){
//         return l*b;
//     }
//     public static void main(String []args){
//         main result=new main();
//         System.out.println("Area of circle: "+result.area(7));
//         System.out.println("Area of rectangle: "+result.area(7,15));
//     }
// }
// -----------------------------------------------------------------------------------------------
// Example4:
// class main {
//     void display() {
//         System.out.println("No Parameter");
//     }
//     void display(int a) {
//         System.out.println("Parameter: " + a);
//     }
//     public static void main(String[] args) {
//         main answer=new main();
//         answer.display();
//         answer.display(5256);
//     }
// }
// ----------------------------------------------------------------------------------
// Example5:simple calculator using method overloading
// class main {
//     double add(double a, double b){
//         return a+b;
//     }
//     double sub(double a,double b){
//         return a-b;
//     }
    
//     int multiply(int a, int b) {
//         return a * b;
//     }
//     double multiply(double a, double b) {
//         return a * b;
//     }
//      int div(int a,int b){
//         return a/b;
//     }

//     public static void main(String[] args) {
//         main result = new main();
//         System.out.println("Addition:"+result.add(15.25,69.24));
//         System.out.println("Subtraction:"+result.sub(78.02,65.12));
//         System.out.println("Multiply:"+result.multiply(5,10));
//         System.out.println("Multiply:"+result.multiply(2.5,3.5));
//         System.out.println("Division:"+result.div(45,5));
//     }
// }
// --------------------------------------------------------------------------------------------------------------------------------------
//Type2:Method overriding
// Example1:
// class parent{
//     void display(){
//         System.out.println("parent dispaly");
//     }
// }
// class child extends parent{
//     void display(){
//         super.display();
// super keyword ->display both parent and child class
//         System.out.println("child display");
//     }
// }
// class main{
//     public static void main(String[] args) {
//         parent p=new child();
//         p.display();
//     }
// }
// -----------------------------------------------------------------------------------------------------------------------------------------
// Example2:
// class Birds{
//     void sound(){
//         System.out.println("Birds makes sounds");
//     }
// }
// class HummingBird extends Birds{
//     void sound(){
//         super.sound();
//         System.out.println("It makes Humming sound");
//     }
// }
// class main{
//     public static void main(String[] args) {
//         Birds B=new HummingBird();
//         B.sound();

//     }
// }
// ------------------------------------------------------------------------------------------------------------------------
// Example3.
// class Bank{
//     int rate(){
//         return 5;
//     }
// }
// class Canara extends Bank{
//     int rate(){
//         return 8;
//     }
// }
// class main{
//     public static void main(String[] args) {
//         Bank result=new Canara();
//         System.out.println("Rate:"+result.rate());
//     }
// }
// -----------------------------------------------------------------------------------------------------------------
// Example4:
// class Vehicle {
//     void speed() {
//         System.out.println("Vehicle Speed");
//     }
// }

// class Car extends Vehicle {
//     void speed() {
//         super.speed();
//         System.out.println("Car Speed 100 km/h");
//     }
// }

// class main {
//     public static void main(String[] args) {
//         Vehicle v = new Car();
//         v.speed();
//     }
// }
// ------------------------------------------------------------------------------------------------------------
// Example5:
// class Shape {
//     void area() {
//         System.out.println(" Area");
//     }
// }

// class Circle extends Shape {
//     void area() {
//         super.area();
//         System.out.println("Area of circle=3.14*r*r");
//     }
// }
// class main {
//     public static void main(String[] args) {
//         Shape s = new Circle();
//         s.area();
        
//     }
// }
// ---------------------------------------------------------------------------------------------
// Example using interfaces
interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Square implements Shape {
    public void draw() {
        System.out.println("Drawing Square");
    }
}

public class main {
    public static void main(String[] args) {
        Shape s1 = new Circle();
        Shape s2 = new Square();
        s1.draw();  
        s2.draw();  
    }
}






