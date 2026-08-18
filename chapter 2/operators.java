
import java.util.Scanner;

public class operators {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = 12;
        int b = 24;
        int sum = a + b;
        int subtractions = a - b;
        int multi = a * b;
        int div = a / b;
        int modul = a % b;

        System.out.println("a + b = " + sum);  // this are example of a arithemetics operators 
        System.out.println("a - b = " + subtractions);
        System.out.println("a * b = " + multi);
        System.out.println("a / b = " + div);
        System.out.println("a % b = " + modul);
    }
}
