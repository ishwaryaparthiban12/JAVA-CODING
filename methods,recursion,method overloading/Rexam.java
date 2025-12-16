// 1.factorial program
   public class Rexam {
//     public static int factorial(int n) {
//          if (n == 0){
//             return 1;
//             }
//          else{
//            return n * factorial(n - 1);
//          }
//      }
//      public static void main(String[] args) {
//          System.out.println(factorial(5)); 
//      }
//  }

// 2.fibbonici series
// public static int fib(int n) {
//         if (n <= 1) 
//        {
//              return n;
//        }
//        else{
//         return fib(n - 1) + fib(n - 2);
//        }
//     }
//     public static void main(String[] args) {
//         System.out.println(fib(6)); 
//     }
// } 

// 3.sum on n natural numbers
//     public static int sum(int n) {
//         if (n == 0) 
//         {
//           return 0;
//         }
//         else{
//             return n + sum(n - 1);
//         }
// }
//     public static void main(String[] args) {
//         System.out.println(sum(50)); 
//     }
// }
// 4.print numbers 1 to n
//  public static void print(int n) {
//         if (n == 0) 
//         {
//            return ;
//         }
//         else{ 
//            print(n - 1);
//            System.out.print(n + " ");
//         }
//     }
//     public static void main(String[] args) {
//         print(15); 
//     }
// }
// 5.gcd
//  public static int gcd(int a, int b) {
//         if (b == 0) 
//         {
//            return a;
//          }
//         else{
//               return gcd(b, a % b);
//          }
// }
//     public static void main(String[] args) {
//         System.out.println(gcd(256, 598)); 
//     }
// }
//  6.power of a number
    public static int power(int base, int exp) {
         if (exp >= 0) 
         {
          return base * power(base, exp - 1);
          }
          else {
           return 1;
          }
 }
     public static void main(String[] args) {
         System.out.println(power(5, 2)); 
     }
 }