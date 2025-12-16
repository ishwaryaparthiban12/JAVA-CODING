//  1.creating a File using code
// import java.io.File;
// import java.io.IOException;
// public class Main {
//     public static void main(String[] args) {
// 
//         try {
//             File result = new File("ISHU.txt");
//             if (result.createNewFile()) {
//                 System.out.println("File Created : " + result.getName());
//             } else {
//                 System.out.println("File Already Created");
//             }
//         } catch (IOException e) {
//             System.out.println("An Error Occurred");
//         }
//     }
// }
// ----------------------**********************************---------------------------------
// 2.Filewrite using java code
// import java.io.FileWriter;
// import java.io.IOException;
// public class Main {
//     public static void main(String[] args) {
//         try {
//             FileWriter answer = new FileWriter("ISHU.txt");
//             answer.write(" Hello Ishwarya! Welcome to VS Code to Create More Projects");
//             answer.close();
//             System.out.println("Successfully Process Done");
//         } catch (IOException e) {
//             System.out.println("Error Occurred");
//         }
//     }
     
// }
// *********************************************************************************************
// 3.Read file
// import java.io.File;
// import java.io.FileNotFoundException;
// import java.util.Scanner;
// public class Main {
//     public static void main(String[] args) {
//         File answer = new File("ISHU.txt");
//         try (Scanner result = new Scanner(answer)) {
//             while (result.hasNextLine()) {
//                 String data = result.nextLine();
//                 System.out.println(data);
//             }
//         }
//         catch(FileNotFoundException e){
//             System.out.println("Error Occurred");
//         }
//     }
// }
// ***********************************************************************************************
// 4.getName(),getAbsoluteFile(),canWrite(),canRead(),length()
// import java.io.File;
// public class Main {
//     public static void main(String[] args) {
//         File answer = new File("ISHU.txt");
//         if (answer.exists()) {
//             System.out.println(answer.getName());
//             System.out.println(answer.getAbsoluteFile());
//             System.out.println(answer.canWrite());
//             System.out.println(answer.canRead());
//             System.out.println(answer.length()); 
//         // length represents in Byte only
//         } else {
//             System.out.println("File Does Not Exist");
//         }
//     }
// }
// **************************************************************
// 5.Deleting a file
// import java.io.File;
// public class Main {
//     public static void main(String[] args) {
//         File answer = new File("prithvi.txt");
//         if (answer.delete()) {
//             System.out.println("Deleted the File : " + answer.getName());
//         } else {
//             System.out.println("Failed to Delete the File");
//         }
//     }
// }
// *************************************************************************
// 6.mkdir()-is used to create a new direcctory(Folder)in file system
// import java.io.File;
// public class Main {
//     public static void main(String[] args) {
//         File result = new File("PRANITHA");
//         if (result.mkdir()) {
//             System.out.println("Directory created successfully: " +result .getName());
//         } else {
//             System.out.println("Failed to create directory");
//         }
//     }
// }
// ******************************************************************************
// 7.delete a directory
// Important: delete() only works if the directory is empty.
//  it contains files/subdirectories, need to delete them first

import java.io.File;
public class Main {
    public static void main(String[] args) {
        File dir = new File("PRANITHA");
        if (dir.delete()) {
            System.out.println("Directory deleted successfully.");
        } else {
            System.out.println("Failed to delete directory.");
        }
    }
}


 
 
 
 
 






       

            
   
    

