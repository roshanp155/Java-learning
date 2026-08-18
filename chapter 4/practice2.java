import java.util.Scanner;

public class practice2 {
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);


        System.out.println("enter the first Marks");
        int marks1 = sc.nextInt();
        System.out.println("enter the second Marks");
        int marks2 = sc.nextInt();
        System.out.println("enter the third Marks");
        int marks3 = sc.nextInt();

        int totalmarks = (marks1+marks2+marks3)/3;


        if(marks1>=33 && marks2>=33 && marks3>=33 && totalmarks>=44) {

            System.out.println("you are passed with marks off ");

        }

        else{

            System.out.println("!Sorry you are faill Your Marks is ");
        }





    }
}