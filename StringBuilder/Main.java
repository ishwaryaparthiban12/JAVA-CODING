public class Main{
    public static void main(String[] args){
        // 1.StringBuilder
        // StringBuilder result=new StringBuilder("welcome to SBI ATM");
        // System.out.println(result);
        // ------------------------------------------------------------------
        // 2.append()
        // StringBuilder result=new StringBuilder("Try");
        // result.append(" Again later");
        // System.out.println(result);
        //---------------------------------------------------------------------
        // 3.insert()
        // StringBuilder result=new StringBuilder("come again");
        // result.insert(5,"baby ");
        // System.out.println(result);
        // --------------------------------------------------------------------
        // 4.replace()
        // StringBuilder result=new StringBuilder("Try Again");
        // result.replace(4,9,"baby");
        // System.out.println(result);
        // ---------------------------------------------------------------------
        // 5.toString()->convert string builder into text
        // StringBuilder result=new StringBuilder("React js");
        // System.out.println(result);
        // String str=result.toString();
        // System.out.println(str);
        // ----------------------------------------------------------------------
        // 6.delete()   3<6->3,4,5 ,string character starts with 0
        // StringBuilder result=new StringBuilder("shawarma");
        // result.delete(3, 6);
        // System.out.println(result);
        // -----------------------------------------------------------------------
        // 7.deleteCharAt()
        // StringBuilder answer=new StringBuilder("programming");
        // System.out.println(answer);
        // answer.deleteCharAt(6);
        // System.out.println(answer);
        // -------------------------------------------------------------------------
        // 8.reverse()
        // StringBuilder answer=new StringBuilder("spring boot");
        // System.out.println(answer);
        // answer.reverse();
        // System.out.println(answer);
        // -------------------------------------------------------------------------
        // 9.substring()-> extracting parts of string
        // StringBuilder answer=new StringBuilder("Java Script");
        // System.out.println(answer.substring(2, 6));
        // System.out.println(answer);
        // --------------------------------------------------------------------------
        // 10.setCharAt()-> Set character at selective index
        // StringBuilder answer=new StringBuilder("past");
        // System.out.println(answer);
        // answer.setCharAt(1, 'o');
        // System.out.println(answer);
        // --------------------------------------------------------------------------
        // 11.charAt()->extract single string using index
        // StringBuilder answer=new StringBuilder("HTML");
        // System.out.println(answer);
        // System.out.println(answer.charAt(2));
        // ----------------------------------------------------------------------------
        // 12.Length()
        // StringBuilder answer=new StringBuilder("Hello Beautiful");
        // System.out.println(answer);
        // System.out.println(answer.length());
        // -----------------------------------------------------------------------------
        // 13.capacity() and ensurecapacity()->Ensures that the capacity is at least equal to the specified minimum.
        // StringBuilder result=new StringBuilder("Beautiful");
        // System.out.println("Initial: "+result);
        // System.out.println(result.capacity());
        // result.ensureCapacity(30);
        // System.out.println(result.capacity());
        // -------------------------------------------------------------------------------------------------------------
        // 14.boolean(true/false) using append->Appends the string representation of the boolean argument to the sequence.
        // StringBuilder result = new StringBuilder("Result: ");
        // boolean answer = true;
        // System.out.println(answer);
        // result.append(answer);
        // result.append(false);
        // System.out.println(result);
        // ------------------------------------------------------------------------------------------------------------
        // 15.append(double,float,int,long,(int codePoint))
        // StringBuilder sb = new StringBuilder("Values:- ");
        // // Append a double
        // double d = 12.345;
        // sb.append(d);
        // System.out.println("Double: "+d);
        // // Append a float
        // float f = 9.81f;
        // sb.append(f); 
        // System.out.println("Float: "+f); 
        // // Append an int
        // int i = 42;
        // sb.append(i); 
        // System.out.println("Integer: "+i); 
        // // Append a long
        // long l = 123456789L;
        // sb.append(l);
        // System.out.println("long: "+l);
        // // Append a Unicode code point (int)
        // int codePoint = 0x1F600; // face emoji
        // sb.appendCodePoint(codePoint);
        // System.out.println("codepoint: "+codePoint);
        // ------------------------------------------------------------------------
        //16.	1.lastIndexOf(String str)	->Returns the index within this string of the rightmost occurrence of the specified substring.
        // 2.		lastIndexOf(String str, int fromIndex)	->Returns the index within this string of the last occurrence of the specified substring.
        // StringBuilder sb = new StringBuilder("Happy Travel, and Happy Journey");
        // System.out.println(sb);
        // // 1. lastIndexOf(String str)
        // int lastIndex = sb.lastIndexOf("Happy");
        // System.out.println("Last index of 'Happy': " + lastIndex);
        // // 2. lastIndexOf(String str, int fromIndex)
        // int lastIndexFrom = sb.lastIndexOf("Happy", 10);
        // System.out.println("Last index of 'Happy' from index 10: " + lastIndexFrom);
        // ------------------------------------------------------------------------------------------------------------------------
        // 17.  1.subSequence(int start, int end)	->Returns a new character sequence that is a subsequence of this sequence.
        // 2.substring(int start, int end)	->Returns a new String that contains a subsequence of characters currently contained in this sequence.
        // 3.trimToSize()-> reduce storage used for the character sequence.
        StringBuilder sb = new StringBuilder(50); 
        sb.append("Happy travel and safe journey");

        // 1. subSequence(int start, int end)
        CharSequence subSeq = sb.subSequence(0, 5);
        System.out.println("subSequence(0,5): " + subSeq);

        // 2. substring(int start, int end)
        String subStr = sb.substring(6, 12);
        System.out.println("substring(6,12): " + subStr);

        // 3. trimToSize()
        System.out.println("Capacity before trimToSize: " + sb.capacity());
        sb.trimToSize(); 
        System.out.println("Capacity after trimToSize: " + sb.capacity());



    }

}

    
    

    