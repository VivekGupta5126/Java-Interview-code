
// find the fabonacci series of a number
package JavaPracticeCode;

public class FabonacciSeries {
    public static void main(String[] args) {
        int n =8;
        int firstnumber= 0;
        int secondnumber =1;
        int nextnumber=0;
        for(int i=1;i<=n;i++){
            nextnumber= firstnumber+secondnumber;
            firstnumber=secondnumber;
            secondnumber=nextnumber;
        }
        System.out.println(firstnumber);
    }
}
