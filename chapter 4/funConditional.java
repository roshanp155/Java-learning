import java.util.Scanner;    // logic think by Roshan Patel in a think way

public class funConditional {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);    

        System.out.println("Enter the weather condition:");
        String weather = sc.nextLine();

        if (weather.equals("Sunlight")) {
            System.out.println("No Rain Today");
        } else {
            System.out.println("It is a Rainy Weather");
        }

        sc.close();
    }
}

