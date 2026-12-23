import java.util.Scanner;

public class swap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int c = a;
        a = b;
        b = c;

        System.out.println("first number: "+ a);
        System.out.print("second number: " + b);
        sc. close();    
    }
    
}
