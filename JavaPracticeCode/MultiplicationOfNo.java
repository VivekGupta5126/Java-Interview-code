// Find the multiplication  of the given number

package JavaPracticeCode;
public class MultiplicationOfNo {
    public static void main(String[] args) {
        int no=324;
        int mul=1;
        while (no!=0) {  
            int rem= no%10;
            mul=mul*rem;
            no=no/10;
        }
        System.out.println(mul);
    }
}
