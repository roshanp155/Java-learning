import java.util.Scanner;



public class practice3 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);


        int givenNumber = 23;


System.out.println("enter the number ");
int userNumber  = sc.nextInt();


        boolean result = givenNumber > userNumber;

        System.out.println(result);

        sc.close();
    }
}

