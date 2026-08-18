
import java.util.Scanner;


public class practice5 {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
System.out.println("enter the day number ");
int day =sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("thursday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            default:
                throw new AssertionError();
        }
    }
}
