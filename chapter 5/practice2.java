
public class practice2 {

    public static void main(String[] args) {

        int sum = 0;
        int n = 6;// yaha likho ki hame kaha tak even numbers chaiye 
        

        for (int i = 1; i <= n; i++) {

            System.out.println(2 * i -1);  // ye odd number print ho gye 
            // System.out.println(2 * i );  // ye even number print ho gye 


            // sum = sum+(2*i);   // ye even number ka sum he 
            sum = sum+(2*i-1);   // ye odd number ka sum he  
            // i = 1 == 1X2 = 2
            // i = 2 == 2X2 = 4
            //........
        }

        System.out.println("sum is=" + sum);
        // System.out.println("sum is=" + sum);

    }
}
