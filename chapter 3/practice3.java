public class practice3 {
    public static void main(String[] args) {
        

        // String Letter = "Dear </Name/> , Thanks a Lot "; METHOD 1
         String Letter = " Dear Name , Thanks a Lot ";     // method 2 

        System.out.println(Letter);
        System.out.println(Letter.replace("Name", "Roshan"));  // method 2 

        // Letter = Letter.replace("</Name/>", "Roshan"); METHOD 1
        // System.out.println(Letter);
    }
}
