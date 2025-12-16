// Example1:
// enum Days{ 
//     Monday,Tuesday,Wednesday,Thursday,Friday,saturday,sunday
// }
// public class main {
//     public static void main(String[] args) {
//         Days result1=Days.Monday;
//         System.out.println(result1);
//         Days result2=Days.Wednesday;
//         System.out.println(result2);
//         Days result3=Days.Friday;
//         System.out.println(result3);
//     }
    
// }
// -------------------------------------------------------------------------------------------
// Example2:school student details
// enum studentDetails{
//     Name,DOB,Age,Place,BloodGroup
// }
// public class main{
//     public static void main(String[] args) {
//         studentDetails answer1=studentDetails.Name;
//         System.out.println(answer1);
//         studentDetails answer2=studentDetails.DOB;
//         System.out.println(answer2);
//         studentDetails answer3=studentDetails.Age;
//         System.out.println(answer3);
//         studentDetails answer4=studentDetails.Place;
//         System.out.println(answer4);
//         studentDetails answer5=studentDetails.BloodGroup;
//         System.out.println(answer5);

//     }
// }
// -----------------------------------------------------------------------------------------------
// Example3:looping 
// enum colours{
//     Red,Yellow,Green
// }
// public class main{
//     public static void main(String[] args) {
//         for(colours c:colours.values()){
//             System.out.println(c);

//         }
//     }
// }
// -------------------------------------------------------------------------------------------------------
// Example4:Switch statements(traffic signal)
// enum colours{
//     Red,Yellow,Green+++
// }
// public class main{
//     public static void main(String[] args) {
//         colours c=colours.Yellow;
//         switch(c){
//             case Red:
//                 System.out.println("STOP");break;
//             case Yellow:
//                 System.out.println("READY");break;
//             case Green:
//                 System.out.println("GO");break;
//         }
//     }
// }
// -----------------------------------------------------------------------------------------------------------
// Example5: 8. Enum Inside Class
// public class main {

//     enum Gender { MALE, FEMALE }

//     public static void main(String[] args) {
//         Gender result = Gender.FEMALE;
//         System.out.println(result);
//     }
// }
// ---------------------------------------------------------------------------------------------------------------
// Example6:15. Enum in Array
// enum Animal { TIGER, LION,ELEPHANT }

// public class main {
//     public static void main(String[] args) {
//         Animal[] arr = Animal.values();
//         System.out.println(arr[2]);
//     }
// }
// -----------------------------------------------------------------------------------------------------------
// Example7:11. Enum valueOf
// enum Fruit {CUSTARDAPPLE,WATERMELON,ORANGE,GRAPES  }

// public class main {
//     public static void main(String[] args) {
//         Fruit f = Fruit.valueOf("GRAPES");
//         System.out.println(f);
//     }
// }
// ----------------------------------------------------------------------------------------
// Example8: Enum Comparison
enum Role { USERNAME,PASSWORD }

public class main {
    public static void main(String[] args) {
        String PASSWORD="Ishwarya";
        String CONFIRMPASSWORD="Ishwarya";
        if (PASSWORD.equals(CONFIRMPASSWORD)){
            System.out.println("LOGIN SUCCESSFUL");
        }
        else{
            System.out.println("INVALID PASSWORD-RETRY");
        }
    }
}




















