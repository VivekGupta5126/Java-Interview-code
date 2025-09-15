// find the sum of the given number

package JavaPracticeCode;

public class SumOfNo {
    public static void main(String[] args) {
        int no =533;
        int sum =0;
        while (no!=0) {
            int rem=no%10;
            sum = sum+rem;
            no=no/10;
        }
        System.out.println(sum);
    }
}

