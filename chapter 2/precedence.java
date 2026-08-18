public class precedence{


    public static void main(String[] args) {
        
        int result1 = 2 + 3 * 4;     // 2 + 12 = 14
int result2 = (2 + 3) * 4;   // 5 * 4 = 20
int result3 = 2*3 + 4/5-3;   //  jaha par dono same precendence vale operators aa jate
//  he vaha par hame left to right assosiavity rules ka use karege jese hamne isme kiya he 

System.out.println(result1);
System.out.println(result2);
System.out.println(result3);

    }
}