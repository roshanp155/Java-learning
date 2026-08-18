
// import java.util.Scanner;

// public class Switch{

//     // switch ka use tab karte he ham hamare paas multiple choices hoti he choice karne ke liye     

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);


//         System.out.println("enter your age");
//         int age = sc.nextInt();


//         switch (age) {
//             case 16:
//             System.out.println("your age is 16 and you are teenagers");
//                 break;
            
//             case 18:
//             System.out.println("your age is 18 and you are able to find crush ");
//             break;
            
//             case 20:

//             System.out.println("your age is 20 you need to a job for survive");


//             default:
//         }
//     }
// }





import java.util.Scanner;

public class Switch{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Day Number (1-7): ");
        int day = sc.nextInt();

        switch (day) {

            case 1:
                System.out.println("Today is Monday");
                break;

            case 2:
                System.out.println("Today is Tuesday");
                break;

            case 3:
                System.out.println("Today is Wednesday");
                break;

            case 4:
                System.out.println("Today is Thursday");
                break;

            case 5:
                System.out.println("Today is Friday");
                break;

            case 6:
                System.out.println("Today is Saturday");
                break;

            case 7:
                System.out.println("Today is Sunday");
                break;

            default:
                System.out.println("Invalid Day Number");
        }

        sc.close();
    }
}
