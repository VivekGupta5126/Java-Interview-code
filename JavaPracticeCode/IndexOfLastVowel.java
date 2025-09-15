// Find the index of last vowel in the given  string

package JavaPracticeCode;
public class IndexOfLastVowel {
    public static void main(String[] args) {
        String str="viveka";
        for(int i=str.length()-1;i>=0;i--){
            char ch = str.charAt(i);
            if(ch=='a'|| ch=='e'|| ch=='i' || ch=='o'||ch=='u'){
                System.out.println(i);
                break;
            }
        }
    }
}
