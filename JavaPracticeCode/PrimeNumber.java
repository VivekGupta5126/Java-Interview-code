package JavaPracticeCode;

public class PrimeNumber {
    public static void main(String[] args) {
        int n=6;
        boolean flage = true;
        for(int i=2; i<=n/2;i++){
            if(n%i==0){
                flage = false;
                break;
            }
        }
        if(flage){
            System.out.println("Number is prime number");
        }
        else{
            System.out.println("Number is not a prime number");
        }
    }
}
