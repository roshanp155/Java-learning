
import java.util.Scanner;



public class practice4{

    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the year ");
        int year = sc.nextInt();


        if(year%400==0 && year%100!=0 || year%40==0){

            System.out.println("this is a leap years ");
        }

        else{

            System.out.println("this are not a leap years");
        }
    }
}
