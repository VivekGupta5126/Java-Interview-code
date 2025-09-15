//Find the sum of the square of the given number

package JavaPracticeCode;
public class SumOfTheSquareOfNo {
    public static void main(String[] args) {
        int no=222;
        int sum =0;
        while (no!=0) {
            int rem = no%10;
            sum = sum+rem*rem;
            no=no/10;
        }
        System.out.println(sum);
    }
}
