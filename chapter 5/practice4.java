
import java.util.Scanner;


public class practice4 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // # using for loops
int factorial=1;
int n = 3;  
for(int i = 1; i<=n; i++){
    
    factorial = factorial*i;

}

System.out.println("factorial=" + factorial);
    }
}


//# using while loops

// int i =1;
// int n = 3;

// while(i<=n){
//     factorial = factorial*i;
//     i++;
// }

// System.out.println("factorial is :" + factorial);
//     }
// }