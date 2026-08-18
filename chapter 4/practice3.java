
import java.util.Scanner;




public class practice3 {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Income:");
        float income = sc.nextFloat();

        float Tax = 0;

        if(income>=250000 && income<=500000){

            Tax = income*5/100;


        }
        else if(income>500000 && income <=100000){
            Tax = income*20/100;    


        }

        else if(income>100000){
            Tax = income*30/100;
        }

        

        System.out.println("tax to be paid " + Tax);

    }
}
