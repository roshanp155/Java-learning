public class IncreDecre {
    public static void main(String[] args) {
        
// increment operators 
        int i = 5;

        System.out.println(i++); // pehele  print karega value ko  5
        System.out.println(i); // uske baad print karega   6
        System.out.println(++i); // pehele print karega uska baad evoluate karaega   7 
        System.out.println(i); //7

        // decrement operators 

        System.out.println(i--); // 7 
        System.out.println(i); //6
        System.out.println(--i); //5
        System.out.println(i); //5
// quick quize 
        int y = 8;
        int x = ++y +8;    // 9+8=17
        System.out.println(x);


        // char ke saath ye kese use aayega 

        char ch = 'a';

        System.out.println(ch++); //a 
        System.out.println(ch);  //b 

    }
}
