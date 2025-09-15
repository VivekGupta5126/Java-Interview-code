 // check the year is leap year or not
package JavaPracticeCode;

public class LeapYear {
    public static void main(String[] args) {
        int year = 2001;
        if((year%4==0 && year%100!=0)||(year%400==0)){
            System.out.println("year is leap year");
        }
        else{
            System.out.println("year is not a leap year");
        }
    }
}
