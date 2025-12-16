 public class Day6{
public void main(String [] arg){
    // #####
    //   for (int i=1;i<=5;i++){
    //       for(int j=1;j<=5;j++){
    //       System.out.print('#');
    //      }
    //           System.out.println( "");
    //   }
    // ********************************************
    // 1111111
    // .......
    //   for (int p=1;p<=7;p++){
    //      for(int q=1;q<=7;q++){
    //          System.out.print(p);
    //       }
    //           System.out.println( "");
    //   }
    // **********************************************
    // 12345678910
    //  for(int p=1;p<=10;p++){
    //      for (int q=1;q<=10;q++){
    //          System.out.print(q);
    //      }
    //         System.out.println( "");
    //  }
    // ------------------------------------------------------------

    // j o/p -1234567      i o/p  - 7777777
    //     for(int i=7;i>=1;i--){
    //     for(int j=1;j<=7;j++){
    //          System.out.print(j);
    //      }
    //          System.out.println( "");
    //    }
    // ------------------------------------------------------------
    // i o/p 55555  j o/p 54321   (i -row)&(j-coloumn)
        //    for (int i=5;i>=1;i--){
        //     for (int j=5;j>=1;j--){
        //         System.out.print(j);
        //     }
        //         System.out.println(" ");
        //    }
//    1 2 3 4 5
//    6 7 8 9 10
        
    //        int k=1;
    //        for(int i=1;i<=5;i++){
    //          for(int j=1;j<=5;j++){
    //              System.out.print(k+" ");
    //                k++;
    //          }
    //              System.out.println( "");
    // }
    // 1 3 5 7 9
    // 11 13 15 17 19
    //    int k=1;
    //    for(int i=1;i<=5;i++){
    //         for(int j=1;j<=5;j++){
    //             System.out.print(k+ " ");
    //             k+=2;
    //          }
    //             System.out.println("");
    //        }
    // 2 4 6 8 10 
    // 12 14 16 18 20
    //    int k=2;
    //    for(int i=1;i<=5;i++){
    //         for(int j=1;j<=5;j++){
    //             System.out.print(k+ " ");
    //             k+=2;
    //          }
    //             System.out.println("");
    //        }
         
        //     for (char i = 'A'; i <= 'P'; i++) {
        //          for (char j = 'A'; j <= 'P'; j++) { 
        //          System.out.print(i+" "); 
        //    } 
        //         System.out.println( "");
        //  }
        
            // for (char i = 'A'; i <= 'P'; i++) {
            //    for (char j = 'A'; j <= 'P'; j++) { 
            //          System.out.print(j+" "); 
            // } 
            //           System.out.println( "");

            //   for(int i=1;i<=7;i++){
            //       for(int j=1; j<=i;j++){
            //           System.out.print("*");
            //       }
            //          System.out.println("");
            //   }

            //  for(char i='E';i>='A';i--){
            //     for(char j='E';j>='A';j--){
            //          System.out.print(i+" ");
            //      }
            //         System.out.println("");    
            //     }

            // for(char m='E';m>='A';m--){
            //     for(char n='E';n>='A';n--){
            //         System.out.print(m+ " ");
            //     }
            //        System.out.println("");
            // }

            //  char o='A';
            //  for(char m='A';m<='E';m++){
            //      for(char n='A';n<='E';n++) {
            //          System.out.print(o);
            //          o++;
            //      }
            //          System.out.println("");
            //  }

            //example 1. *******         i               j
            // ******                    7777777        1234567 
            // *****....                 666666         123456
            //  for(int i=7;i>=1;i--){
            //     for(int j=1; j<=i;j++){
            //       System.out.print("*");
            //       }
            //           System.out.println(""); 
            //   }

            // example2. right angle triangle shape
            // j               i           n
            // 1               1           3
            // 12              22          45
            // 123             333         678
            // 1234            4444        9101112
            // int n=3;
            // for(int i=1;i<=4;i++){
            //     for(int j=1;j<=i;j++){
            //         System.out.print(n);
            //         n++;
            //     }
            //         System.out.println("");
            // }

        // ex3. right angled triangle pattern
        // i                     j
        // 1                     1
        // 22                    12
        // 333                   123
        // 4444                  1234
        // 55555                 12345
        //  for(int i=1;i<=5;i++){
        //      for(int j=1;j<=i;j++){
        //          System.out.print(j);
        //      }
        //       System.out.println(" ");
        //  }

        //ex4. reverse right  triangle pattern
        // i              j            
        // 77777777       1234567
        // 666666         123456
        // 55555          12345
        // 4444           1234
        // 333            123
        // 22             12
        // 1              1
        //    for(int i=7;i>=1;i--){
        //       for(int j=1;j<=i;j++){
        //           System.out.print(i);
        //       }
        //       System.out.println(" ");
        //       }

        // ex5.right angled triangle with reverse number type
        // j                    i
        // 1                    1
        // 21                   22
        // 321                  333
        // 4321                 4444
        // 54321                55555
        //   for(int i=1;i<=5;i++){
        //       for(int j=i;j>=1;j--){
        //          System.out.print(i);
        //       }
        //       System.out.println("");
        //       }

        // ex6.reverse right angle triangle reverse number
        // i           j
        // 55555       54321
        // 4444        4321
        // 333         321
        // 22          21
        // 1           1
        //  for(int i=5;i>=1;i--){
        //     for(int j=i;j>=1;j--){
        //         System.out.print(i);
        //      }
        //         System.out.println("");
        //   }

        // ex7.right angle
        // j             i
        // 5             5
        // 45            44
        // 345           333
        // 2345          2222
        // 12345         11111
        //     for(int i=5;i>=1;i--){
        //         for(int j=i;j<=5;j++){
        //          System.out.print(j);
        //      }
        //          System.out.println(" ");
        //    }

        // ex8.inverted right angle
        // j             i
        // 12345         11111
        // 2345          2222
        // 345           333
        // 45            44
        // 5             5
        //   for(int i=1;i<=5;i++){
        //     for(int j=i;j<=5;j++){
        //       System.out.print(i);
        //   }
        //       System.out.println(" ");
        // }

        // ex9.right angle
        // i                 j              
        // 5                 5
        // 44                54
        // 333               543
        // 2222              5432
        // 11111             54321
        //    for(int i=5;i>=1;i--){
        //         for(int j=5;j>=i;j--){
        //           System.out.print(i);
        //       }
        //           System.out.println(" ");
        //     }

        // ex10.inverted right angle
        // j               i
        // 54321           11111
        // 5432            2222
        // 543             333
        // 54              44
        // 5               5
        //   for(int i=1;i<=5;i++){
        //         for(int j=5;j>=i;j--){
        //           System.out.print(i);
        //       }
        //           System.out.println(" ");
        //     }

//11.   *****
//      *   *
//      *   *
//      *****
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5;j++){
        //         if(i==1||i==5||j==1||j==5){
        //             System.out.print("*");}
        //         else{
        //             System.out.print(" ");
        //          }
        //         }
        //             System.out.println();
        // }

       // 12.
       //    int n=10;
        //   for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
        //         if(i==1||i==n||j==1||j==n){
        //             System.out.print("*");}
        //         else{
        //             System.out.print(" ");
        //          }
        //         }
        //             System.out.println();
        // }

        // 13.  *
        //     ***
        //    *****
        //   *******
        //  *********
        //     int rows = 5;
        //     for (int i = 1; i <= rows; i++) {
        //     // print spaces
        //     for (int j = i; j < rows; j++) {
        //         System.out.print(" ");
        //     }
        //     // print stars
           // for (int k = 1; k <= (2 * i - 1); k++) {      
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        
        //14. *
        //   ***
       //   *****
      //   *******
      //  *********
     //    *******
    //      *****
    //       ***
    //        *
        int n = 5;
        // upper half
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // lower half
        for (int i = n - 1; i >= 1; i--) {
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }

} 
 }

                
            
            

       


 
 