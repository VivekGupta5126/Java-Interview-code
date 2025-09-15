// Reverse a string 
package JavaPracticeCode;

public class ReverseString {
    public static void main(String[] args) {
    /*String str ="Vivek";
    String result ="";
    for(int i=str.length()-1; i>=0;i--){
        result = result+str.charAt(i);
    }
    System.out.println(result);
}
}
*/


// another method

String str = "Vivek";
String s1 []= str.split("");
for(int i=s1.length-1;i >=0; i-- ){
    System.out.print(s1[i]);
}
    }
}