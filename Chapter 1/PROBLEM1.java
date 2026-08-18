import java.util.Scanner;

public class PROBLEM1{

    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);

    System.out.println("enter  Marks 1 ");
    float marks1= sc.nextFloat();

    System.out.println("enter marks 2 ");
    float marks2 = sc.nextFloat();

    System.out.println("enter  Marks 3");
    float marks3= sc.nextFloat();

    System.out.println("enter marks 4 ");
    float marks4 = sc.nextFloat();

    System.out.println("enter marks 5 ");
    float marks5 = sc.nextFloat();


    float totalMarks =  marks1 + marks2 + marks3 + marks4 + marks5;

    float percentage =  (totalMarks/500) *100;

    System.out.println("percentage is " +percentage  + "%");




        
    }
}








