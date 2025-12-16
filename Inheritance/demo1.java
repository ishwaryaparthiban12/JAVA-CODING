// Inheritance->one class acquires the properties and methods of another class
// Type1.Single Inheritance
// Example1.Animal->dog
// class Animal{
//     void sound(){
//         System.out.println("Animal Sound");
//     }
//     void eat(){
//         System.out.println("Animal Eat");
//     }
// }
// class Dog extends Animal{
//     void bark(){
//         System.out.println("Dog Barking");
//     }
// }
// class demo1{
//     public static void main(String[] args) {
//         Dog D=new Dog();
//         D.sound();
//         D.bark();
//         D.eat();
//     }
// }
// ---------------------------------------------------------------------------------------------
// Example2
// class Vehicle{
//     void run(){
//         System.out.println("Vehicle Running");
//     }
// }
// class car extends Vehicle{
//     void wheel(){
//         System.out.println("car has 4 wheel");
//     }
// }
// class demo1{
//     public static void main(String[] args) {
//         car c=new car();
//         c.run();
//         c.wheel();
//     }
// }
// ------------------------------------------------------------------------------------------
// Exaample3: Parent with Data Member and Child Extending 
// class Employee { 
//     int salary = 455000; 
// } 
//  class Programmer extends Employee { 
//     int bonus = 100000; 
// } 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Programmer p = new Programmer(); 
//         System.out.println("Salary: " + p.salary); 
//         System.out.println("Bonus: " + p.bonus); 
//     } 
// }
// --------------------------------------------------------------------------------------------
// Example4:Example 4: Inheritance with Constructor
// class Person { 
//     Person() { 
//         System.out.println("Person Constructor"); 
//     } 
//     void displayPerson() { 
//         System.out.println("This is a Person"); 
//     } 
// } 
 
// class Student extends Person { 
//     Student() { 
//         System.out.println("Student Constructor"); 
//     } 
//     void displayStudent() { 
//         System.out.println("This is a Student"); 
//     } 
// } 
 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Student s = new Student(); 
//         s.displayPerson(); 
//         s.displayStudent(); 
//     } 
// }
// -------------------------------------------------------------
// Example5:  Bank Account 
// class BankAccount { 
//     double balance = 75000.25; 
//     void deposit(double amount) { 
//         balance += amount; 
//         System.out.println("Deposited: " + amount); 
//     } 
// }
//  class SavingsAccount extends BankAccount { 
//     void displayBalance() { 
//         System.out.println("Current Balance: " + balance); 
//     } 
// } 
 
// public class demo1 { 
//     public static void main(String[] args) { 
//         SavingsAccount acc = new SavingsAccount(); 
//         acc.deposit(15000.25); 
//         acc.displayBalance(); 
//     } 
// }
// ***************************************************************************************************************************
// TYPE2:Multilevel Inheritance(Grand parent->parent->child) Example1
 
// class University {
//     void uni() {
//         System.out.println("University: Anna University");     
//     }
// }
// class College extends University {
//     void clg() {
//         System.out.println("College:A.V.C. College OF Engineering");
//     }
// }
// class Student extends College{
//     void stu(){
//         System.out.println("Studnet Name : Ishwarya");
//     }
// }
// class demo1{
//     public static void main(String[] args) {
//         Student S=new Student();
//         S.uni();
//         S.clg();
//         S.stu();
//    }
// }
// -----------------------------------------------------------------------------------
// Example 2
// Electronics -> Mobile -> Smartphone
// class Electronics{
//     void elec(){
//         System.out.println("Electronic Items Details");
//     }
// }
 
// class Mobile extends  Electronics{
//     void mobile(){
//         System.out.println("Mobile Brand Details");
//     }
// }
 
// class Smartphone extends  Mobile{
//     void smart(){
//         System.out.println("Smartphone - Samsaung,Redmi,Oneplus,Motorolo, IPhone");
//     }
// }
 
// class demo1{
//     public static void main(String[] args) {
//         Smartphone S=new Smartphone();
//         S.elec();
//         S.mobile();
//         S.smart();
//     }
// }
// -------------------------------------------------------------------------------------------------
// Example3.Animal->Mammal->Dog
// class Animal { 
//     void eat() { 
//         System.out.println("Animals eat food"); 
//     } 
// } 
 
// class Mammal extends Animal { 
//     void breathe() { 
//         System.out.println("Mammals breathe air"); 
//     } 
// } 

// class Dog extends Mammal { 
//     void bark() { 
//         System.out.println("Dog barks"); 
//     } 
// } 
 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Dog d = new Dog(); 
//         d.eat(); 
//         d.breathe(); 
//         d.bark(); 
//     } 
// }
// --------------------------------------------------------------------------------------
// Example4.person->Emplyoee->Manager
// class Person { 
//     void displayPerson() { 
//         System.out.println("I am a person"); 
//     } 
// } 
// class Employee extends Person { 
//     void displayEmployee() { 
//         System.out.println("I am an employee"); 
//     } 
// } 
// class Manager extends Employee { 
//     void displayManager() { 
//         System.out.println("I am a manager"); 
//     } 
// } 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Manager m = new Manager(); 
//         m.displayPerson(); 
//         m.displayEmployee(); 
//         m.displayManager(); 
//     } 
// }
// ----------------------------------------------------------------------------
// Example5.shape->Rectangle->Box
// class Shape { 
//     double length = 10.5; 
// } 
 
// class Rectangle extends Shape { 
//     double breadth = 5.2; 
// } 
 
// class Box extends Rectangle { 
//     void displayArea() { 
//     double area = length * breadth; 
//     System.out.println("Area of Rectangle:  " + area); 
//     } 
// } 
 
// public class demo1{ 
//     public static void main(String[] args) { 
//         Box b = new Box(); 
//         b.displayArea(); 
//     } 
// }
// -------------------------------------------------------------------------------------
// Example6.Vehicle -> Car -> ElectricCar  
// class Vehicle { 
//     void start() { 
//         System.out.println("Vehicle starts"); 
//     } 
// } 
 
// class Car extends Vehicle { 
//     void fuel() { 
//         System.out.println("Car uses petrol or diesel"); 
//     } 
// } 
 
// class ElectricCar extends Car { 
//     void charge() { 
//         System.out.println("Electric car uses battery charging"); 
//     } 
// } 
 
// public class demo1 { 
//     public static void main(String[] args) { 
//         ElectricCar e = new ElectricCar(); 
//         e.start(); 
//         e.fuel(); 
//         e.charge(); 
//     } 
// } 
// -----------------------------------------------------------------------------------------
// Type3.Hierarchical Inheritance-> One Parent -> Multiple Children
//Example1. Animal -> Cat, Cat
 
// class Animal{
//     void eat(){
//         System.out.println("Amimal Eating");
//     }
// }
// class Dog extends  Animal{
//     void bark(){
//         System.out.println("Dog Barking");
//     }
// }
// class Cat extends  Animal{
//     void meow(){
//         System.out.println("Cat Meowing");
//     }
// }
// class demo1{
//     public static void main(String[] args) {
//         new Dog().eat();
//         new Dog().bark();
//         new Cat().eat();
//         new Cat().meow();
//     }
// }
// ------------------------------------------------------------------
// Example2: Computer -> Laptop, Desktop
// class Computer {
 
//     void comp() {
//         System.out.println("Computer Details");
//     }
// }
// class Laptop extends Computer {
 
//     void lap() {
//         System.out.println("Laptop - SAMSUNG,MAC,HP,LENOVO,DELL,ACER");
//     }
// }
// class Desktop extends Computer {
 
//     void desk() {
//         System.out.println("Desktop - HP, DELL");
//     }
// }
// class demo1 {
//     public static void main(String[] args) {
//         new Laptop().comp();
//         new Laptop().lap();
//         new Desktop().comp();
//         new Desktop().desk();
//     }
// }
// --------------------------------------------------------------------------------------
// EXAMPLE3.vehicle->car->bike
// class Vehicle { 
//     void start() { 
//         System.out.println("Vehicle starts"); 
//     } 
// } 
// class Car extends Vehicle { 
//     void drive() { 
//         System.out.println("Car drives smoothly"); 
//     } 
// } 
// class Bike extends Vehicle { 
//     void ride() { 
//         System.out.println("Bike rides fast"); 
//     } 
// } 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Car c = new Car(); 
//         Bike b = new Bike(); 
//         c.start(); 
//         c.drive(); 
//         b.start(); 
//         b.ride();
//     }
// }
// ------------------------------------------------------------------------------
// EXAMPLE4.shape->circle,rectangle
// class Shape { 
//     void display() { 
//     System.out.println("It is a shape"); 
//     } 
// } 
// class Circle extends Shape { 
//     void area(double radius) { 
//     System.out.println("Area of Circle: " + (3.14 * radius * radius)); 
//     } 
// } 
// class Rectangle extends Shape { 
//     void area(int length, int breadth) { 
//         System.out.println("Area of Rectangle: " + (length * breadth)); 
//     } 
// } 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Circle c = new Circle(); 
//         Rectangle r = new Rectangle(); 
 
//         c.display(); 
//         c.area(15); 
 
//         r.display(); 
//         r.area(15, 20); 
//     } 
// } 
// --------------------------------------------------------------------------------------------------------
// Example5.person-student,teacher
// class Person { 
//     void showDetails() { 
//         System.out.println(" A person"); 
//     } 
// } 
// class Student extends Person { 
//     void study() { 
//         System.out.println("Student studied in the school"); 
//     } 
// } 
// class Teacher extends Person { 
//     void teach() { 
//         System.out.println("Teacher teach subjects"); 
//     } 
// } 
// public class demo1{ 
//     public static void main(String[] args) { 
//         Student s = new Student(); 
//         Teacher t = new Teacher(); 
//         s.showDetails(); 
//         s.study(); 
//         t.showDetails(); 
//         t.teach(); 
//     } 
// } 
// ****************************************************************************************************************
// Multiple inheritance->it doesnt support in java but it supports using Interface.
// Example1.print and show
// interface Printable{
//     void print();
// }
// interface Showable{
//     void show();
// }
// class Test implements Printable,Showable{
//     public void print(){
//     System.out.println("Printing.....");
// }
// public void show(){
//     System.out.println("Showing......");
// }
// }
// class demo1{
//     public static void main(String[]args){
//         new Test().print();
//         new Test().show();

//     }
// }
// -------------------------------------------------------------------------------------------------
// Example2. calculator using interface
// interface Add{
//     int add(int a,int b);
// }
// interface Mul{
//     double mul(double a,double b);
// }

// class Calculator implements Add, Mul{
//     public int add(int a,int b){
//         return a + b;
//     }
//     public double mul(double a,double b){
//         return a - b;
//     }

// }
// class demo1{
//     public static void main(String[] args) {
//         Calculator C=new Calculator();
//         System.out.println("Addition: "+C.add(25,25));
//         System.out.println("Multiplication: "+C.mul(75.25,25.35));
//     }
// }
// -----------------------------------------------------------------------------
// Example3.interface with Constants and Methods
// interface Vehicle { 
//     int speed = 100; 
//     void start(); 
// } 
 
// interface Engine { 
//     void showEngineType(); 
// } 
 
// class Car implements Vehicle, Engine { 
//     public void start() { 
//         System.out.println("Car runs at a speed of hour= "+ speed+" km/hr" ); 
//     } 
//     public void showEngineType() { 
//         System.out.println("Car run on diesel engine"); 
//     } 
// } 
 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Car c = new Car(); 
//         c.start(); 
//         c.showEngineType(); 
//     } 
// } 
// --------------------------------------------------------------------------------------------------
// Example4.animal behavior
// interface Animal { 
//     void eat(); 
// } 
// interface Pet { 
//     void play(); 
// } 
// class cat implements Animal, Pet { 
//     public void eat() { 
//         System.out.println("cat drinks mik"); 
//     } 
//     public void play() { 
//         System.out.println("cat loves to sit on human lap"); 
//     } 
// } 
 
// public class demo1 { 
//     public static void main(String[] args) { 
//         cat d = new cat(); 
//         d.eat(); 
//         d.play(); 
//     } 
// }
// -----------------------------------------------------------------------------------
// Example5.Bank system
// interface Account { 
//     void deposit(double amount); 
// } 
// interface Loan { 
//     void applyLoan(double amount); 
// } 
// class Customer implements Account, Loan { 
//     double balance = 2500; 
//     public void deposit(double amount) { 
//         balance += amount;  
//         System.out.println("Total Balance in deposit: " + amount); 
//     } 
//     public void applyLoan(double amount) { 
//         System.out.println("Required Loan Amount: " + amount); 
//     } 
//     void showBalance() { 
//         System.out.println("Current Balance: " + balance); 
//     } 
// } 
 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Customer c = new Customer(); 
//         c.deposit(75000.25); 
//         c.applyLoan(10000.25); 
//         c.showBalance(); 
//     } 
// } 
// ***********************************************************************************************************
// Type5;Hybrid Inheritance
// class Parent {
//     void msg() {
//         System.out.println("Parent Class");
//     }
// }

// interface X {
//     void x();
// }
// interface Y {
//     void y();
// }

// class Child extends Parent implements X, Y {
    
//     public void x() {
//         System.out.println("X Method Called");
//     }
 
//     public void y() {
//         System.out.println("Y Method Called");
//     }
// }
// class demo1 {
//      public static void main(String[] args) {
//         Child C = new Child();
//         C.msg();
//         C.x();
//         C.y();
//     }
// }
// ---------------------------------------------------------------------------------------------------
// Example2.Example 1: Single + Multiple Inheritance for Hybrid Inheritance
// interface A { 
//     void methodA(); 
// } 
// interface B { 
//     void methodB(); 
// } 
 
// class C implements A, B { 
//     public void methodA() { 
//         System.out.println("Method A from Interface A"); 
//     } 
//     public void methodB() { 
//         System.out.println("Method B from Interface B"); 
//     } 
//     void methodC() { 
//         System.out.println("Method C from Class C"); 
//     } 
// } 
 
// public class demo1 { 
//     public static void main(String[] args) { 
//         C obj = new C(); 
//         obj.methodA(); 
//         obj.methodB(); 
//         obj.methodC(); 
//     } 
// }
// -----------------------------------------------------------------------------------
// Example3: Multilevel + Interface 
// interface Animal { 
//     void eat(); 
// } 
// class Mammal implements Animal { 
//     public void eat() { 
//         System.out.println("Mammal eats food"); 
//     } 
// }
// class Cat extends Mammal { 
//     void meow() { 
//         System.out.println("Cat meow"); 
//     } 
// } 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Cat c = new Cat(); 
//         c.eat();   
//         c.meow();  
//     } 
// }
// --------------------------------------------------------------------------------------------
// Example4:Example 3: Interface + Multilevel + Hierarchical 
// interface Meansuration { 
//     void display(); 
// } 
// class Shape implements Meansuration{ 
//     public void display() { 
//         System.out.println(" Shapes"); 
//     } 
// } 
// class Square extends Shape { 
//     void area(int side) { 
//         System.out.println("Area of Square: " + (side * side)); 
//     } 
// } 
// class Circle extends Shape { 
//     void area(double radius) { 
//         System.out.println("Area of Circle: " + (3.14 * radius * radius)); 
//     } 
// } 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Square s = new Square(); 
//         Circle c = new Circle(); 
//         s.display(); 
//         s.area(8); 
//         c.display(); 
//         c.area(7.8); 
//     } 
// } 
// ---------------------------------------------------------------------------------------------------
// Example5: Multiple Interface + Class Inheritance 
// interface Engine {
//     void engineType(); 
// } 
// interface Vehicle { 
//     void speed(); 
// } 
// class Car { 
//     void model() { 
//         System.out.println("Car Model: SUV"); 
//     } 
// } 
// class ElectricCar extends Car implements Engine, Vehicle { 
//     public void engineType() { 
//         System.out.println("Electric engine"); 
//     } 
//     public void speed() { 
//         System.out.println("Max speed limit 180 km/h"); 
//     } 
// } 
// public class demo1 { 
//     public static void main(String[] args) { 
//         ElectricCar e = new ElectricCar(); 
//         e.model(); 
//         e.engineType(); 
//         e.speed(); 
//     } 
// }
// -------------------------------------------------------------------------------------------
// Example6:  Person, Employee and Developer 
// interface Work { 
//     void doWork(); 
// } 
// interface Salary { 
//     void calculateSalary(); 
// } 
// class Person { 
//     void displayPerson() { 
//         System.out.println("A Person"); 
//     } 
// } 
// class Employee extends Person implements Work, Salary { 
//     public void doWork() { 
//         System.out.println("Employee is working"); 
//     } 
//     public void calculateSalary() { 
//         System.out.println("Employee salary is calculated"); 
//     } 
// } 
// class Developer extends Employee { 
//         void code() { 
//         System.out.println("Developer creates code"); 
//     } 
// } 
// public class demo1 { 
//     public static void main(String[] args) { 
//         Developer d = new Developer(); 
//         d.displayPerson(); 
//         d.doWork(); 
//         d.calculateSalary(); 
//         d.code(); 
//     } 
// } 
// ---------------------------------------------------------------------------------------------------------------------







 
 

 
 
 
 
 
 






