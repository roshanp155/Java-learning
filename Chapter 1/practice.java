
import java.util.Scanner;

// user se kese imput lete he vo sikhne vale he ham baicallly ok 
public class practice {

    public static void main(String[] args) {

        Scanner input  = new Scanner(System.in);


        System.out.println("enter first number ");
        float num1 = input.nextFloat();


        System.out.println("enter second number");
        float num2 = input.nextFloat();


       float sum = num1 + num2;

       System.out.println("the sum is " + sum);   // yaad rakhna hame kisi bhi strings ya variables ko jodna ho to ham + ka use karege 
        

    }
}
