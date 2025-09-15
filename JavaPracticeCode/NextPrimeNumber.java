// find the next prime number of a number
package JavaPracticeCode;

public class NextPrimeNumber {
    public static void main(String[] args) {
        int n=7;
        for(int j=n+1;j<=100;j++){
            int no=j;
            boolean flage = true;
            for(int i=2;i<=Math.sqrt(no);i++){
                if(no%i==0){
                    flage=false;
                    break;
                }
            }
            if(flage){
                System.out.println(no);
                break;
            }
        }
    }
}
