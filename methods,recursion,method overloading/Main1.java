// Method overloading
public class Main1 {
    static int add (int a,int b){
        return a+b;
    }
    static double add(double a, double b){
        return a+b;
    }
    static String add(String a,String b){
        return a+b;
    }
    public static void main(String[]arg){
       int answer1 = add(89, 55); 
       double answer2 = add(521.78, 3211.542);
       String answer3 = add("V", "I"); 
       System.out.println(answer1);
       System.out.println(answer2); 
       System.out.println(answer3);
    
    }
    }


