// scanner->It is a java class used to take input from the user.
import java.util.Scanner;

public class scanner{
    public static void main(String[]arg){
// Type1:nextInt()->Reads an integer using if else statement
        // System.out.println("Enter Your mark: ");
        // Scanner sc=new Scanner(System.in);
        // int mark=sc.nextInt();
        // if (mark>=90) {
        //     System.out.println("Student Grade:A");
        // }else if (mark>=80) {
        //     System.out.println("Student Grade:B");
        // }else if(mark>=65){
        //     System.out.println("Student Grade:C");
        // }else{
        //     System.out.println("Re Apppear");
        // }
// ------------------------------------------------------------
// 2.check even or odd using if else
    //   System.out.println("Enter the number :");
    //   Scanner sc=new Scanner(System.in);
    //   int number=sc.nextInt();
    //   System.out.println("Number :");
    //   if(number%2==0){
    //     System.out.println("Even Number");
    //   }else{
    //     System.out.println("Odd Number");
    //   }
// --------------------------------------------------------------------
// 3.check palindrome number
    // System.out.println("Enter the Number:");
    // Scanner sc = new Scanner(System.in);
    // int number = sc.nextInt();
    // int original=number;
    // int reversed = 0;

    // for ( int i = number; number > 0; number = number / 10) {
    //     int digit = number % 10;
    //      reversed = reversed * 10 + digit;
    //  }

    // String result=(original==reversed)?"It is Palindrome Number":"It is Not a Palindrome Number";
    // System.out.println(result);
// ----------------------------------------------------------------------
// 4.Get two input and multiply
// System.out.println("Enter first number:");
// System.out.println("Enter second number:");
// Scanner sc= new Scanner(System.in);
// int a=sc.nextInt();
// int b=sc.nextInt();
// int c=a*b;
// System.out.println("Mutiply of the two numbers:"+c);
// -----------------------------------------------------------------------------------
//  5.Get input from the user as Employee Name,age,city,phone number,salary details
// Scanner sc=new Scanner(System.in);
// System.out.print("Enter Emplyoee Name:");
//     String name=sc.nextLine();
// System.out.print("Enter Employee Register Number: ");
//     long regnum=sc.nextLong();
//     sc.nextLine();
// System.out.print("Enter Employee Age: ");
//     int age = sc.nextInt();
//     sc.nextLine();
// System.out.print("Enter Employee City Name: ");
//     String city = sc.nextLine();
// System.out.print("Enter Employee Phone Number: ");
//     long phone = sc.nextLong();
// System.out.print("Enter Employee Salary: ");
//     double salary = sc.nextDouble();
// System.out.println("\n---- Employee Details ---");
// System.out.println("Employee Name: " + name);
// System.out.println("Employee Register Number: " + regnum);
// System.out.println("Employee Age: " + age);
// System.out.println("Employee City Name: " + city);
// System.out.println("Employee Phone Number: " + phone);
// System.out.println("Employee Salary: " + salary);
//     sc.close();
// ----------------------------------------------------------
// 6.find perimeter of circle
// Scanner sc=new Scanner(System.in);
// System.out.print("Enter the value:");
//     double r = sc.nextDouble();
//     // perimeter of circle=2*3.14*r
//     double perimeter = 2*3.14 * r ;
// System.out.println("Perimeter of circle = " + perimeter);
// ------------------------------------------------------------
// 7.check largest number using nested
// Scanner sc=new Scanner(System.in);
// System.out.print("Enter the M:");
// double m=sc.nextDouble();
// System.out.print("Enter the N:");
// double n=sc.nextDouble();
// System.out.print("Enter the o:");
// double o=sc.nextDouble();
// if(m>n){
//     if(m>o){
//         System.out.println("M is  largest number");
//     }else{
//         System.out.println("O is largest number");
//     }
// }
// else{
//     if(n>o){
//         System.out.println("N is largest number");
//     }else{
//         System.out.println("O is largest number");
//     }
//  }
// ---------------------------------------------------------------------------
// 8.check voting age
//  Scanner sc = new Scanner(System.in);
//  System.out.print("Enter the Age: ");
//      int age = sc.nextInt();
//  System.out.println((age>=18)? "Eligible for voting" : "Not Eligible for voting");
// -------------------------------------------------------------------------------
// 9.Multiply table 
// Scanner sc=new Scanner(System.in);
// System.out.print("Enter the value:");
//         int n = sc.nextInt();
//         for (int i = 1; i <= 15; i++) {
//             System.out.println(i+"*"+n+"="+i*n);
//         }
// ---------------------------------------------------------
// 10.Table using while loop
// Scanner sc=new Scanner(System.in);
// System.out.print("Enter the value:");
//         int n = sc.nextInt();
//         int i=1;
//         while(i<15){
//             System.out.println(i+"*"+n+"="+i*n);
//             i++;
//         }
// ------------------------------------------------------------------------
// 11.simple interest
// Scanner sc=new Scanner(System.in);
// System.out.print("Enter the Principle:");
// double p=sc.nextDouble();
// System.out.print("Enter the Number of Years:");
// double r=sc.nextDouble();
// System.out.print("Enter the rate of interest:");
// double n=sc.nextDouble();
// double si=(p*n*r)/100;
// double Amount=si+p;
// System.out.println("Simple Interest:"+si);
// System.out.println("Amount:"+Amount);
// ----------------------------------------------------------------------------
// 12.student mark percentage
// Scanner sc=new Scanner(System.in);
// System.out.print("Subject 1-Digital Electronics:");
// int DE=sc.nextInt();
// System.out.print("Subject 2-Electronics Circuits:");
// int EC =sc.nextInt();
// System.out.print("Subject 3-Circuit Theory:");
// int CT=sc.nextInt();
// System.out.print("Subject 4-DSP:");
// int DSP=sc.nextInt();
// double total=DE+EC+CT+DSP;
// double percentage=total/4;
// System.out.println("Total:"+total);
// System.out.println("percentage:"+percentage);
// ---------------------------------------------------------------------------------------------
// 13.Prime number
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a number: ");
        // int num = sc.nextInt();
        // boolean isPrime = true;

        // if (num <= 1) {
        //     isPrime = false;
        // } else {
        //     for (int i = 2; i <= num / 2; i++) {
        //         if (num % i == 0) {
        //             isPrime = false;
        //             break;
        //         }
        //     }
        // }

        // if (isPrime) {
        //     System.out.println(num + " is a prime number.");
        // } else {
        //     System.out.println(num + " is not a prime number.");
        // }

        // sc.close();
// ----------------------------------------------------------------------------
// 14.Armstrong number
//  Scanner sc = new Scanner(System.in);
//         System.out.print("Enter a number: ");
//         int num = sc.nextInt();
//         int original = num;
//         int digits = String.valueOf(num).length();
//         int sum = 0;

//         while (num > 0) {
//             int digit = num % 10;
//             sum += Math.pow(digit, digits);
//             num /= 10;
//         }

//         if (sum == original) {
//             System.out.println(original + " is an Armstrong number.");
//         } else {
//             System.out.println(original + " is not an Armstrong number.");
//         }
// ------------------------------------------------------------------------------
// 15.Reverse a string
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a string: ");
        // String input = sc.nextLine();

        // String reversed = "";
        // for (int i = input.length() - 1; i >= 0; i--) {
        //     reversed += input.charAt(i);
        // }

        // System.out.println("Reversed string: " + reversed);
        // sc.close();
// --------------------------------------------------------------------------
// 16.Reverse a number
 Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int reversed = 0;
        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num = num / 10;
        }

        System.out.println("Reversed number: " + reversed);
        sc.close();




         
    }
}


    




        
    
