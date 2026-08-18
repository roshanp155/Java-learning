
import java.util.Scanner;






public class PROBLEM5 {
    
    public static void main(String[]args){

Scanner sc = new Scanner(System.in);

System.out.println("enter the number ");

if(sc.hasNextInt()){

    System.out.println("its is a integer value ");
}

else{

    System.out.println("its is  not a integer value ");

    if(sc.hasNextInt()){
        System.out.println("it is a integer value ");

    }

    else{

        System.out.println("it is not integer ");
    }
}
}
}