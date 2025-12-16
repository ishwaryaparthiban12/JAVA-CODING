// import java.util.Arrays;
// import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        // 1.string declaration in array
        // String [] result={"Name:ISHWARYA","Register Number:820314106020","Email Id:pranitha@gmail.com","College Name:AVC College Of Engineering"};
        // System.out.println(result[0]);
        // System.out.println(result[1]);
        // System.out.println(result[2]);
        // System.out.println(result[3]);
// -------------------------------------------------------------------------------------------------------------------------------------------------------
        // 2.int declaration
        //  int []marks={90,95,98,99,92};
        //  System.out.println(marks[4]);
// ----------------------------------------------------------------------------------------------------
        // 3.double declaration
        // double[]salary={10000.50,20000.75,50000.25,35754.25};
        // System.out.println("Salary:"+salary[3]);
// --------------------------------------------------------------------------------------------------------
        // 4.float example in array
        // float[]temperature={98.8f,100.2f,99.3f,97.6f,100.2f};
        // System.out.println("Temperature in Fahrenheit:"+temperature[3]);
// ---------------------------------------------------------------------------------------------------------
        // 5.replace()
        // String[] subjects={"VLSI","Digital Electronics","Embedded","Electronic Circuits"};
        // System.out.println(subjects[2]);
        // subjects[2]="Circuit Theory";
        // System.out.println(subjects[2]);
// -------------------------------------------------------------------------------------------------------
        //6.length()
        // String[] subjects={"VLSI","Digital Electronics","Embedded","Electronic Circuits"};
        // System.out.println(subjects.length);
// ----------------------------------------------------------------------------------------------------
        // 7.new
        // String FullStack[] =new String[4];
        // FullStack[0]="Java HTML CSS BS JS";
        // FullStack[1]="React JS Redux";
        // FullStack[2]="Core Java OOPS Java Collections";
        // FullStack[3]="Spring Boot Database MYSQL API Postman API";
        // System.out.println(FullStack[0]);
        // System.out.println(FullStack[2]);
        // --------------------------------------------------------------------------------------------------
        // 8.using for loop
        // String[] answer = {"Diary Milk", "Five Star", "Kit Kat", "Milk Bar"};
        // for (int i = 0; i < answer.length; i++) {
        //             System.out.println(answer[i]);
        // } 
        // ------------------------------------------------------------------------------------------------
        // 9.int using for loop
        // int[] salary={20000,30000,40000,50000,60000};
        // for(int i=0;i<salary.length;i++){
        //       System.out.println(salary[i]);
        //  }
        // -----------------------------------------------------------------------------------------------
        // 10. sum
        // int numbers[] = {2, 4, 6, 8,10,12,14,16};
        // int sum = 0;
        // for (int i = 0; i < numbers.length; i++) {
        //     sum += numbers[i];
        //     System.out.println(sum);
        //   }
        //   System.out.println("Sum of the numbers:"+sum);
        // ---------------------------------------------------------------------------------------------
        // 11.enhanced for  loop
        // String[] flavour={"Apple","Orange","Watermelon","Muskmelon"};
        // for (String juices : flavour) {
        //     System.out.println(juices);

        // }
        // ----------------------------------------------------------------------------------------------
        // 12.find largest   of the numbers
        // int[] m= {45,2546,78,1047555,252};
        // int max = m[0];
        // for(int n : m) if(n > max) max = n;
        // System.out.println(max);
        // ----------------------------------------------------------------------------------------------
        // 13.find smallest of the numbers
        // int[] a = {10,8784,959,237,154};
        // int min = a[0];
        // for(int x : a) {
        //     if(x < min){ 
        //         min = x;
        //     }
        // }
        // System.out.println(min);
        // }
        // ------------------------------------------------------------------------------------------------
        // 14.search element in an array
        // int[] a = {12,19,15,27,2,6,7};
        // int element = 7;
        // boolean result = false;
        // for(int x : a){
        //     if(x == element){
        //          result = true;
        //     }
        // System.out.println(result ? "Found" : "Not Found");
        // ------------------------------------------------------------------------------------------------
        // 15.count even and odd numbers
        // int[] a = {58,25,45,65,21,75};
        // int even=0, odd=0;
        // for(int x : a){
        //     if(x%2==0){
        //         even++;
        //     }else{
        //         odd++;
        //     }
        // }
        // System.out.println("Even number: "+even);
        // System.out.println("Odd number:"+odd);
        // ------------------------------------------------------------------------------------------------
        // 16.Reverse array
        // int[] a = {2,4,6,8,10};
        // for(int i=a.length-1;i>=0;i--){
        //     System.out.print(a[i] + " ");
        // ---------------------------------------------------------------------------------------------------
        // 17.copy one array to another
        // int[] a = {1,2,3,4,5};
        // int[] b = new int[a.length];
        // for(int i=0;i<a.length;i++) {
        //    System.out.print(b[i] = a[i]);
        // }
        // ------------------------------------------------------------------------------------------------
        // 18.check possitive or negative number
        // int[] a = {28954,-10246,456,-585,0,35213};
        // int pos=0, neg=0;
        // for(int x : a){
        //     if(x>=0) {
        //         pos++;
        //     }
        //     else {
        //         neg++;
        //    }
        // }
        // System.out.println("Positive=" + pos );
        // System.out.println("Negative="+ neg);
        // ----------------------------------------------------------------------------------------------------
        // 19.check frequency of each element->count number of  elements are repeated
        // int[] a = {1,2,2,3,1,4,5,5,65,55,75,55,65};
        // int[] freq = new int[100];
        // for(int x : a) {
        //     freq[x]++;
        // }
        // for(int i=0;i<freq.length;i++){
        //     if(freq[i] > 0){
        // System.out.println(i + " ->" + freq[i]);
        //     }
        // }
        // ---------------------------------------------------------------------------------------------------
        // 20.ascending array -toString()
        // int[] a = {140,60,402,90,80,1220,140};
        // Arrays.sort(a);
        // System.out.println(Arrays.toString(a));
        // -------------------------------------------------------------------------------------------------
        // 21.descending array -specific method=(collection.reverseOrder()) requires a comparator
        // int =used for performance and memory efficiency,Integer =lika a comparator for sorting
        // Integer[] numbers = {12, 5, 20, 8, 15};
        // Arrays.sort(numbers, Collections.reverseOrder());
        // System.out.println("Array in descending order: " + Arrays.toString(numbers));
        // -----------------------------------------------------------------------------------------------
        // 22.Insert element at a position
        // int[] a = {45, 25, 32, 45, 56};
        // int pos = 2;  
        // int number = 99;  
        // for (int i = a.length - 1; i > pos; i--) {
        //     a[i] = a[i - 1];
        // }
        // a[pos] = number;
        // for (int x : a) {
        //     System.out.print(x + " ");
        // }
        // -------------------------------------------------------
        // 23.delete at a position
        // int[] a = {11, 21, 43, 54, 65};
        // int pos = 2;  
        // for (int i = pos; i < a.length - 1; i++) {
        //     a[i] = a[i + 1];
        // }
        // for (int i = 0; i < a.length - 1; i++) {
        //     System.out.print(a[i] + " ");
        // }
        // ----------------------------------------------------------
        // 24.merge two elements
        // int[] a = {1,2,3};
        // int[] b = {4,5,6};
        // int[] c = new int[a.length + b.length];
        // for(int i=0;i<a.length;i++){
        //     c[i] = a[i];
        // }
        // for(int i=0;i<b.length;i++){
        //    c[i + a.length] = b[i];
        // }
        // for(int x : c) {
        //     System.out.print(x + " ");
        // }
        // ----------------------------------------------------------
        // 25.find second largest number
        // int[] a = {10, 30, 20, 50, 40};
        // int max1 = -1, max2 = -1;
        // for (int x : a) {
        //     if (x > max1) {
        //         max2 = max1;
        //         max1 = x;
        //     } else if (x > max2 && x != max1) {
        //         max2 = x;
        //     }
        // }
        // System.out.println(max2);
        // -----------------------------------------------------
        // 26.remove duplicate elements
        // int[] a={1,2,2,3,3,4};
        // int n=a.length;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         if(a[i]==a[j]){
        //             for(int k=j;k<n-1;k++){
        //                 a[k]=a[k+1];
        //             }
        //             n--;
        //             j--;
        //         }
        //     }
        // }
        // for(int i=0;i<n;i++){
        //     System.out.print(a[i]+" ");
        // }
        // ------------------------------------------------------
        // 27.count occurence of a number -how many times a specific number present in an array
        // int[] a={1,2,2,3,2};
        // int key=2,count=0;
        // for(int x:a){
        //     if(x==key){
        //         count++;
        //     }
        // }
        // System.out.println(count);
        // --------------------------------------------------------------
        // 28.average 
        // int[] a={10,20,30,40,50};
        // int sum=0;
        // for(int x:a){
        //     sum+=x;
        // }
        // System.out.println("Average:"+sum/(double)a.length);
        // -------------------------------------------------------------
        // 29.swap first and last element
        int[] a = {1,2,3,4,5};
        int temp = a[0];
        a[0] = a[a.length-1];
        a[a.length-1] = temp;
        for(int x : a){
            System.out.print(x + " ");
        }




    }
}


        

 


        

 

        
    
    

    






        
        




        

    
