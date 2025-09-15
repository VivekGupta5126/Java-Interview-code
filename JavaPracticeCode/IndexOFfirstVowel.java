// Find the index of first vowel in the give string

package JavaPracticeCode;

public class IndexOFfirstVowel {
    public static void main(String[] args) {
        String str ="vivek";
        for(int i=0;i<=str.length()-1;i++){
            char ch= str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                System.out.println(i);
                break;
            }
        }
    }
    
}
