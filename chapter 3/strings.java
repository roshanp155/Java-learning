import java.util.Scanner;

public class strings{

    public static void main(String[]args){
   
        Scanner sc = new Scanner(System.in);
        // String name = "roshan";

        // System.out.println("hello " + name); // print ln are use to add new line or print in new line 
        // System.out.format("hello roshan"); // ham formate ka use sam print ki tarah hi karte he ye dono same hi he 


        System.out.print("enter your name: ");
        // String Name = sc.next();  Next se sirf aage vala words print hoga puri strings kabhi bhi print nahi hogi   
        String Name = sc.nextLine(); // nextline strings ke liye use karte he ham 


        System.out.println(Name);

    }
}