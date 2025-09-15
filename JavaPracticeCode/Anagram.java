// check the string is anagram or not 

package JavaPracticeCode;
import java.util.Arrays;
public class Anagram {
    public static void main(String[] args) {
        String s1="silent";
        String s2="listen";
        if(s1.length()!=s2.length()){
           System.out.println("Not an anagram"); 
           return;
        }
            char c1[]=s1.toCharArray();
            char c2[]=s2.toCharArray();
            Arrays.sort(c1);
            Arrays.sort(c2);
            if(Arrays.equals(c1, c2)){
            System.out.println("anagram");
        }
        else{
            System.out.println("not a anagram");
        }
    }
}
