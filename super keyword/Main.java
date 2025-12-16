// super keyboard-> refers to the immediate parent class object. 
// super keyword to access parent variable
// class parent{
//     int x=150;
// }
// class Main extends parent{
//     int x=300;
// void show(){
//     System.out.println(x);
//     System.out.println(super.x);
//     }
// public static void main(String[] args) {
//     new Main().show();
//     }
// }
// -----------------------------------------------------------------------------
// Example2.Method call-using super to call parent method
// class parent{
//     void show(){
//         System.out.println("parent method");
//     }
//     }
// class Main extends parent{
//     void show(){
//         super.show();
//         System.out.println("child method");
//     }
// public static void main(String[] args) {
//     new Main().show();
//     }
// }
// ---------------------------------------------------------------------------------
// Example3.using super () to call parent constructor
class parent{
    parent(){
        System.out.println("parent constructor");
    }
}
class Main extends parent{
    Main(){
        super();
        System.out.println("child constructor");
    }
    public static void main(String[] args) {
        new Main();
    }
}



