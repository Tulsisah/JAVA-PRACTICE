import java.util.Scanner;
public class tax {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the price:");
        float price = sc.nextInt();

        // int price = 100;
        float tax = price + (price * 18 /100);
        System.out.println("price you entered : " + price);
        System.out.println(" Total price after including tax: " + tax);
        sc.close();
    }
}