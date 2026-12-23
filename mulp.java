import java.util.Scanner;
public class mulp {
    public static float calculatemulp(float a, float b) {
        return a*b;
    }
    public static void main(String[] args){


        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first num:" );
        float a = sc.nextInt();
        System.out.println("enter the second no:");

        float b= sc.nextInt();

        System.out.println("the product is: " + calculatemulp(a,b));
    }
}