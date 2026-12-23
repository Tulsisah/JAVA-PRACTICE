import java.util.Scanner;
public class even_odd {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first no:");
        float num1 = sc.nextInt();
        /*System.out.println("Enter first no:");
        int num2 = sc.nextInt();*/
        if ( ((num1%2)==0))
        {
            System.out.println("number is even");
        }
        else
        {
            System.out.println("number is odd.");
        }

    }
}