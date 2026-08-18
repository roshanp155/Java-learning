
import java.util.Scanner;


public class PROBLEM3{

    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);
 
        float Maths = 45;
        float English = 90;
        float JAva = 85;

        float cgpa = (Maths+English+JAva)/30;

        System.out.println("your cgpa is " + cgpa);


    }
}