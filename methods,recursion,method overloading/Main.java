public class Main {
// static void myMethod(){
//    System.out.println("welcome to credoz systemz");
// }
//  public static void main(String[]arg){
    // myMethod();
// }

//method type 1. without arg,without return type
// static void add(){
//     int m=1000;
//     int n=20000;
//     System.out.println(m+n);
//  }
// public static void main(String[]arg){
//    add();
// }

//2. with arg,without return type
// static void mul(int a,int b,int c,int d,int e){
//     int result=a*b*c*d*e;
//     System.out.println(result);
// }
// public static void main(String[]arg){
//       mul(10 ,  20, 30, 40, 50);
// }

//3. without arg with return type
//  static int mul(){
//      int m=90;
//      int n=89;
//      return m*n;
//  }
//  public static void main(String[]arg){
//    System.out.println(mul());
// }

//4. with arg ,with return type
//  static int add(int p,int q,int r){
//      return p+q+r;
//  }
//  public static void main(String[]arg){
//    System.out.println(add(450,250,100));
// }

// 5.using string
// static void myMethod(String fname, String lname,int Age){
//     System.out.println("Name-"+fname+""+lname+"  Age-"+Age);
// }
//  public static void main(String[]arg){
//   myMethod("Ishwarya ","Parthiban",28);
// }

// 6.without return type
// static void checkAge(int age){
//     if(age>=18){
//         System.out.println("Access Accepted");
//     }
//     else{
//         System.out.println("Access Rejected");
//     }
// }
//   public static void main(String[]arg){
//     checkAge(15);
// }


// 7. with return type
static String checkAge(int age) {
     if(age>=18){
            return "Access Accepted";
     }
    else{
         return"Access Rejected";
     }
}
 public static void main(String[]arg){
     System.out.println(checkAge(58));
    }
}


    

