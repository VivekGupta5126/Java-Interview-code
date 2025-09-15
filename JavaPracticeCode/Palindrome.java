// Check the String is palindrome or not.
package JavaPracticeCode;

public class Palindrome {
    public static void main(String[] args) {
       /* String str = "Level";
        String result = "";
        for(int i=str.length()-1; i>=0;i--){
            result = result+str.charAt(i);
        }
        if(str.equals(result)){
            System.out.println("String is palindrome");
        }
        else{
            System.out.println("String is not a palindrome");
        }
    }
}*/



//  Check the palindrome or not by using equalIgnoreCase
  
 String str = "LeveL";
 String result ="";
 for(int i = str.length()-1;i>=0;i--){
    result= result+str.charAt(i);
 }
 if(str.equalsIgnoreCase(result)){
    System.out.println("String is palindrome");
 }
 else{
    System.out.println("String is not a palindrome");
 }
    }}
