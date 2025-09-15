 // Check the string is panagram or not

package JavaPracticeCode;
import java.util.TreeSet;
public class Panagram {
    public static void main(String[] args) {
       String str= "quick brown fox jump over the lazy dogs";
       str.replaceAll(" ", "");
       TreeSet<Character> t1 = new TreeSet<>();
       for(int i=0;i<=str.length()-1;i++){
        char ch = str.charAt(i);
        if(ch>='a' && ch<='z'){
            t1.add(ch);
        }
    }
        if(t1.size()==26){
            System.out.println("String is panagram");
        }
        else{
            System.out.println("Not a panagram");
        }
       }
    }
