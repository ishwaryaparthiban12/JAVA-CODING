// Encapsulation->process of wrapping of data&code together into a single unit and protecting the data from direcct access.
// EXAMPLE=1:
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
//     public static void main(String[]args){
//         person p=new person();
//         p.setName("Pranitha Prithvi");
//         System.out.println(p.getName());
//     }
// }
// ---------------------------------------------------------------------------------------------------------------------------------------
// EXAMPLE-2:
// class student{
//     private String name;
//     private int age;
//     public void setDetails(String n,int a){
//         name=n;
//         age=a;
//     }
//     public void show(){
//         System.out.println(name+" "+age);
//     }
// }
//  class demo{
//         public static void main(String[]args) {
//             student s=new student();
//             s.setDetails("Ishwarya",28);
//             s.show();
//         }
//     }
// ---------------------------------------------------------------------------------------------------------------
// Example3.To check bank balance
// class Bank{
//     private double balance;
//     public void deposit(double amount){
//         balance+=amount;
//     }
//     public double getBalance(){
//         return balance;
//     }
// }
// class demo{
//     public static void main(String[] args) {
//         Bank B=new Bank();
//         B.deposit(10700.70);
//         B.deposit(50052.50);
//         System.out.println("Balance="+B.getBalance());
//     }
// }
// ---------------------------------------------------------------------------------------------------
// example4.
// class Car { 
//     private String model; 
//     private int year; 
    
//     public void setModel(String m,int y) {
//         model=m;
//         year=y;
//     }
//     public void show(){
//         System.out.println("car model:  "+model+" "+"car year: "+year);
//     }
// } 
// class demo { 
//     public static void main(String[] args) { 
//         Car c = new Car(); 
//         c.setModel("Renault Lodge",2015);
//         c.show();
//     }
// }
// ------------------------------------------------------------------------------------------------------
// Example5.student marks
class Marks { 
    private int digitalElectronics; 
    private int circuitTheory; 
    private int electronicCircuit; 
 
    public void setMarks(int de, int ct, int ec) { 
        digitalElectronics=de; 
        circuitTheory=ct; 
        electronicCircuit=ec; 
    } 
 
    public void show() { 
        System.out.println("DigitalElectronics:"+digitalElectronics);
        System.out.println("CircuitTheory:"+circuitTheory);
        System.out.println("ElectronicCircuit:"+electronicCircuit);
    }
}
 
public class main{ 
    public static void main(String[] args) { 
        Marks m = new Marks(); 
        m.setMarks(85, 90, 95); 
        m.show();
    } 
}



    
    

