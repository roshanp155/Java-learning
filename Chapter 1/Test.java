import java.util.Scanner;



public class Test{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        

        System.out.println("Enter Marks 1");
        int marks1 = sc.nextInt();
        System.out.println("Enter Marks 2");
        int marks2 = sc.nextInt();
        System.out.println("Enter Marks 3");
        int marks3 = sc.nextInt();
        System.out.println("Enter Marks 4");
        int marks4 = sc.nextInt();
        System.out.println("Enter Marks 5");
        int marks5 = sc.nextInt();


       int totalmarks =  marks1+marks2+marks3+marks4+marks5;

        float Percentage = (totalmarks/500.0f)*100;


        System.out.println("Your Percentage is: " + Percentage);

    }
    
}
