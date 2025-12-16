// constructor ->class name=method name for easy access
// Types:1.Defaault constructor
// public class Main {
//     int age;
//     // create a class attribute or data members

//     // to create  a class constructors for main class
//     public Main(){
//         age=28;
//         // set the value for the class attribute to age
//     }
//     public static void main(String[]args){
//         Main answer=new Main();
//         System.out.println(answer.age);
//     }
    
// }
// **********************************************************
// 2.string 
// public class Main {
//     String  Name;
//     public Main(){
//         Name="prithvi";
//     }
//     public static void main(String[]args){
//         Main answer=new Main();
//         System.out.println(answer.Name);
//     }
    
// }
// *********************************************************
// 3.parameterized constructor(argument passed)
// public class Main{
//     int age;
//     public Main(int value){
//         age=value;
//     }
//     public static void main(String[]arg){
//         Main answer=new Main(28);
//         System.out.println(answer.age);

// }
    
// }
// **************************************************************
// 4.ex2.parameteized constructor
// public class Main{
//     String name;
//     int age;
//     double salary;
//     public Main(String n,int a,double s){
//         name=n;
//         age=a;
//         salary=s;
//     }
//     public static void main(String[] args) {
//         Main answer=new Main("Ishwarya",28,65000);
//         System.out.println(answer.name);
//         System.out.println(answer.age);
//         System.out.println(answer.salary);
//     }

// }
// *************************************************
// 5.Default constructor example
// class Main{
//     Main(){
//         System.out.println("Welcome to Disney Wolrd");
//     }
//     public static void main(String[] args){
//          new Main();
//     }
        
//     }
// ***************************************************
// 6.value initialize
// class Main{
//     String name;
//     Main(){
//         name="Ishwarya";
//     }
//     public static void main(String[] args) {
//         Main answer=new Main();
//         System.out.println("Name="+answer.name);
//     }
// }
// *****************************************************
// 7.copy constructor
// class Main{
//     int m;
//     Main(int a){
//         m=a;
//     }
//     Main(Main obj){
//          m=obj.m;
//     }
//     public static void main(String[]arg){
//         Main d1=new Main(6545);
//         Main d2=new Main(d1);
//         System.out.println(d2.m);
//     }

//     }
// *****************************************************
// 8.constructor overloading
// class Main{
//     // default constructor
//     Main(){
//         System.out.println("No Arg Constructor");
//     }

//     // parameterized constructor
//     Main(int x){
//         System.out.println("parameterized constructor"+x);
//     }
//     public static void main(String[]args){
//         new Main();
//         new Main(950);
//     }
//     }
// ****************************************************
// 9.example of copy constructor
// class Main {
//     String brand;
//     int year;

//     Main(String b, int y) {
//         brand = b;
//         year = y;
//     }
//     Main(Main c) {
//         brand = c.brand;
//         year = c.year;
//     }
//     void display() {
//         System.out.println(brand + " - " + year);
//     }
//     public static void main(String[] args) {
//         Main c1 = new Main("Honda City", 2025);
//         Main c2 = new Main(c1); 
//         c2.display();
//     }
// }
// ****************************************************
// 10.default constructor
// class Main {
//     Main(int n) {
//         System.out.println("Square = " + (n * n));
//     }

//     public static void main(String[] args) {
//         new Main(7854);
//     }
// }
// ***************************************************
// 11.default constructor
// class Main{
//     Main(int a, int b) {
//         System.out.println("Sum = " + (a + b));
//     }

//     public static void main(String[] args) {
//         new Main(1450,2750);
//     }
// }
// ******************************************************
// 12.default constructor
// class Main{
//     Main(String msg) {
//         System.out.println("Message Length = " + msg.length());
//     }

//     public static void main(String[] args) {
//         new Main("Hello ishu");
//     }
// }
// ***********************************************************
// 13.constructor overloading example
// class Main {
//     double width, height, depth;
// //  default
//     Main() { 
//     width = height = depth = 10;
//     }
//  // parameterized
//     Main(double w, double h, double d) {
//     width = w;
//     height = h;
//     depth = d;
//     }
//     double volume() {
//     return width * height * depth;
//     }

//     public static void main(String[] args) {
//     Main b1 = new Main();
//     Main b2 = new Main(55, 67, 74);
//     System.out.println("Volume1: " + b1.volume());
//     System.out.println("Volume2: " + b2.volume());
// }
// }
// *************************************************************
// 14.example of constructor using this keyword
// class Main {
//     String name;
//     int age;
//     Main(String name, int age) {
//         this.name = name; 
//     // this -> current object
//         this.age = age;
//     }
//     void display() {
//         System.out.println("Name: " + name + ", Age: " + age);
//     }
//     public static void main(String[] args) {
//         Main p1 = new Main("pranitha", 1);
//         p1.display();
//     }
// }
// ***************************************************************
    


       
    

