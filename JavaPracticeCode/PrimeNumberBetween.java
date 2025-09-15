// Find the prime number between 1 to 100

package JavaPracticeCode;

public class PrimeNumberBetween {
    public static void main(String[] args) {
        for(int j=2;j<=100;j++){
            int no=j;
            boolean flage = true;
            for(int i=2;i<=Math.sqrt(no);i++){
                if(no%i==0){
                    flage= false;
                    break;
                }
            }
            if(flage){
                System.out.print(no+" ");
            }
        }
    }
}
