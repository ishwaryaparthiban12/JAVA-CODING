// Exception->TO handle runtime errors
// public class Main {
 
//     public static void main(String args[]) {
        //1. Division by Zero - ArithmeticException
        // int a = 15 / 0;
        // System.out.println(a);
        // 20%0
        // int a=20%0;
        // System.out.println(a);
        // ---------------------------------------------
        // 2.try....catch
        // try {
        //        int num = 510 / 0;
        //        System.out.println(num);
        //    } catch (ArithmeticException e) {
        //       System.out.println("Cannot Divide by Zero");
        //  }
        // ------------------------------------------------
        // 3.ArrayOutOfBound
        // Array Index Out of Bounds
        // try {
        //     int num[]={45,22245,7895,4567,452};
        //     System.out.println(num[7]);
        //     }catch (ArrayIndexOutOfBoundsException e) {
        //     System.out.println("Invalid Array Index");
        // }
        // --------------------------------------------------
        // 4.String Index Out of Bounds
        // try {
        //      String S = "Digital Electronics";
        //      System.out.println(S.charAt(45));
        // } catch (StringIndexOutOfBoundsException e) {
        //      System.out.println("Invalid Character Index");
        //  }
        // -----------------------------------------------------------
        // 5.Number Format Error
        // try{
        //     int check = Integer.parseInt("PIP");
        //     System.out.println(check);
        //  } catch (NumberFormatException e) {
        //     System.out.println("Invalid Number Format");
        // }
        // ------------------------------------------------------------
        //6. Null Pointer Exception
        // try {
        //     String q = null;
        //     System.out.println(q.length());
        // } catch (NullPointerException e) {
        //     System.out.println("Null Value ");
        // } finally {
        //     System.out.println("Try again later- Thank You");
        // }
        // -------------------------------------------------------------
        // 7.custom handling>- Makes error messages clearer and meaningful
        //  Example 1: Custom Exception Class(try and catch )(throw)
// class InvalidAgeException extends Exception {
//     public InvalidAgeException(String message) {
//         super(message);
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         try {
//             checkAge(55); 
//         } catch (InvalidAgeException e) {
//             System.out.println("Custom Handling: " + e.getMessage());
//         }
//     }

//     static void checkAge(int age) throws InvalidAgeException {
//         if (age < 18) {
//             throw new InvalidAgeException("Age must be 18 or above");
//         }
//         System.out.println("Access granted!");
//     }
// }
//-----------------------------------------------------------------------------------------
// 2.custom handling with built in exception
// public class Main {
//     public static void main(String[] args) {
//         try {
//             int result = 20 / 2; 
//         } catch (ArithmeticException e) {
//             System.out.println("Custom Handling: Cannot divide by zero!");
//         } finally {
//             System.out.println("Cleanup done.");
//         }
//     }
// }
// ------------------------------------------------------------------------------------------
// 3.Throw-> “Stop here, something went wrong, handle this exception.”
// It works with both built-in exceptions (like ArithmeticException) and custom exceptions (like InvalidAgeException).
//syntax- throw new ExceptionType("error message");
// public class Main {
//     public static void main(String[] args) {
//         int age = 15;
//         if (age < 18) {
//             throw new ArithmeticException("Age must be 18 or above");
//         }
//         System.out.println("Access granted!");
//     }
// }
// ---------------------------------------------------------------------------------------
// 4.What is a Custom Exception?
// A custom exception is a user-defined exception class .
//  Exception ->  a checked exception (must be declared or caught)
//  RuntimeException -> an unchecked exception (optional to declare/catch).
// steps to create custom exception
//  1. Define a class that extends Exception or RuntimeException.
// 2. Provide constructors (usually one that takes a String message).
// 3.Throw the exception when a rule is violated.
// 4. Handle it using try-catch.
// use
// 1.  get meaningful names like InvalidAgeException.
// 2. Perfect for rules like minimum age, balance limits, invalid input.

// Extending RuntimeException makes it unchecked
// class InsufficientBalanceException extends RuntimeException {
//     public InsufficientBalanceException(String message) {
//         super(message);
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         int balance = 25500;
//         int withdraw = 35000;

//         if (withdraw > balance) {
//             throw new InsufficientBalanceException("Not enough balance to withdraw " + withdraw);
//         }
//         System.out.println("Withdrawal successful!");
//     }
// }
// ------------------------------------------------------------------
//1. Throw 
// import java.util.Scanner;
// public class Main{
//    public static void main(String[]args){
//    Scanner sc=new Scanner(System.in);
//    System.out.print("Enter the Age:");
//    int Age=sc.nextInt();
//         if(Age<18){
//             throw new ArithmeticException("Access Denied");
//         }else{
//             System.out.println("Access Granted");
//         }
//     }
// }
// ----------------------------------------------------------------------
// 2.NULL pointer exception-> an unchecked exception (runtime exception).
// use an object reference that points to null.
// public class Main {
//     public static void main(String[] args) {
//         try {
//             String result = null;
//             System.out.println(result.length());
//         } catch (NullPointerException e) {
//             System.out.println("Exception Found: " + e);
//             System.out.println("Message: " + e.getMessage());
//         }

//         System.out.println("Program continues after handling exception.");
//     }
// }
// **************************************************************************
// 3.ArithmeticException + ArrayIndexOutOfBoundsException
// public class Main {
//     public static void main(String[] args) {
//         try {
//             int result = 10 / 2; 
//             int[] arr = new int[3];
//             System.out.println(arr[5]);
//         } catch (ArithmeticException e) {
//             System.out.println("Arithmetic Exception: " + e.getMessage());
//         } catch (ArrayIndexOutOfBoundsException e) {
//             System.out.println("Array Index Exception: " + e.getMessage());
//         }
//     }
// }
// ******************************************************************************
// 4.
public class Main {
    public static void main(String[] args) {
        // 1. try-catch for ArithmeticException
        try {
            int result = 10 / 0; 
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception: " +"number not divide by zero");
        }

        // 2.try-catch for ArrayIndexOutOfBoundsException
        try {
            int[] arr = new int[3];
            System.out.println(arr[5]); 
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception: " + "array out of index");
        }
        // 3.Null pointer exception

        try {
            String s = null;
            System.out.println(s.length()); 
        } catch (NullPointerException e) {
            System.out.println("Null Exception");
        }
    }
}






    











    








    

