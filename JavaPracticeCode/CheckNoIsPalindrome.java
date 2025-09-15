// Check the given number is palindrome or not 

package JavaPracticeCode;

public class CheckNoIsPalindrome {
    
public static void main(String[] args) {
    int no =262;
    int result=0;
    int copy=no;
    while (no!=0) {
        int rem=no%10;
        result=(result*10)+rem;
        no=no/10;
    }
    if(copy==result){
        System.out.println("Number is palindrome");
    }
    else{
        System.out.println("Number is not a palindrome");
    }
}
}
