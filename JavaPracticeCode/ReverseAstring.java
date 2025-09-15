// Reverse a string Except 1st and last letter;

package JavaPracticeCode;

public class ReverseAstring {
    public static void main(String[] args) {
        String str = "vivek";
        String s1 = str.substring(1,str.length()-1);
        String result = "";
        for(int i=s1.length();i>0;i--){
            result = result + str.charAt(i);
        }
        System.out.println(result);
    }
}
