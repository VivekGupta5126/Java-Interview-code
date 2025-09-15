
// count the character in each word from the sentence
package JavaPracticeCode;

public class CountTheChar {
    public static void main(String[] args) {
        String str= "java is a programming language";
        String s1[]= str.split(" ");
        for(int i=0;i<=s1.length-1;i++){
            System.out.println(s1[i]+" "+ s1[i].length());
        }
    }
}
