
// public class main{
//     int mark=90;

// public static void main (String[]args) {
//     main answer =new main();
//     System.out.println(answer.mark);
// }
// }
// *******************************************************************************************
// 2.multiple objects created
// public class main{
//     String name="Ishwarya";
//     double salary=150.25;
//     public static void main(String[] args) {
//         main result=new main();
//         System.out.println(result.name);
//         System.out.println(result.salary);
//         main result1=new main();
//         result1.name="prithvi";
//         System.out.println(result1.name);
//         result1.salary=250.2;
//         System.out.println(result1.salary);
//     }
// }
// ****************************************************************************************
// 3.2 files access
// public class main{
//     String name="IShwarya";
//     int age=18;
//     double salary=25000;
//     final String place="velacherry";
// }
// ***************************************************************************************************
// 4.static method
// public class main{
//     static void display(){
//         System.out.println("welcome to google meet");
//     }
//     public static void main(String[]args){
//         display();
//     }
        
//  }
// **************************************************************************************************
// 5.public method
// public class main{
//     public void display(){
//         System.out.println("welcome to disney world");
//     }
//     public static void main(String[] args) {
//         main answer=new main();
//         answer.display();
//     }
// }
// ****************************************************************************************************
// 6.default constructor
// public class main{
//     int age;
//     public main(){
//         age=28;
//     }
//         public static void main(String[]args){
//             main answer=new main();
//             System.out.println(answer.age);

//         }
// }
// *****************************************************************************************************
// 7.parameterized constructor
// public class main{
//     int age;
//     public main(int value){
//         age=value;
//     }
//     public static void main(String[] args) {
//         main answer=new main(25);
//         System.out.println(answer.age);

//     }
// }
// *********************************************************************************************
// 8.copy constructor
// public class main{
//     String brand;
//     int year;
//     public main(String b,int y){
//         brand =b;
//         year=y;
//     }
//     main(main c){
//         brand=c.brand;
//         year=c.year;
//     }
//     void display(){
//         System.out.println(brand+"-"+year);
//     }
//     public static void main(String[] args) {
//         main answer1=new main("Honda",2020);
//         main answer2=new main(answer1);
//         answer2.display();
//     }
// }
// *****************************************************************************************************
// 9.Encapsulation
// class person{
//     private String name;
//     public void setName(String n){
//         name=n;
//     }
//     public String getName(){
//         return name;
//     }
// }
// class main{
//     public static void main(String[] args) {
//         person answer=new person();
//         answer.setName("pranitha");
//         System.out.println(answer.getName());
//     }
// }
// ************************************************************************************
// 10.single inheritance
// class Animal{
//     void eat(){
//         System.out.println("Animals are eat");
//     }
// }
// class Cat extends Animal{
//     void meow(){
//         System.out.println("cat make sounds");
//     }
// } 
// public class main{
//     public static void main(String[] args) {
//         Cat answer=new Cat();
//         answer.eat();
//         answer.meow();
//     }
// }
// ***********************************************************************************************
// 11.multilevvel inheritance
// class university{
//     void univ(){
//         System.out.println("Anna university");
//     }
// }
// class college extends university{
//     void clg(){
//         System.out.println("AVC College of Engineering");
//     }
// }
// class Student extends college{
//     void stud(){
//         System.out.println("P.ISHWARYA");
//     }
// }
//  class main{
//     public static void main(String[] args) {
//         Student answer=new Student();
//         answer.univ();
//         answer.clg();
//         answer.stud();    
//     }
// }
// ***************************************************************************************
// 12.Hierarchical Inheritance
// class Animal{
//     void eat(){
//         System.out.println("Animals can eat");
//     }
// }
// class Dog extends Animal{
//     void bark(){
//         System.out.println("Dogs barks");
//     }
// }
// class Cat extends Animal{
//     void meow(){
//         System.out.println("cat make sound like meow");
//     }
// }
// class main{
//     public static void main(String[] args) {
//         Dog d=new Dog();
//         Cat c=new Cat();
//         d.eat();
//         d.bark();
//         c.eat();
//         c.meow();
//     }
// }
// ***********************************************************************************************
// 13.multiple inheritance
interface A{
    void print();
}
interface B{
    void show();
}
class main implements A,B{


}
}
}






