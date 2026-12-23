import java.util.Scanner;

public class finit {
    public static void main(String[] args) {
        float[] array = {122, 23, 51, 10, 20, 40, 809, 90};
        System.out.print("Enter the number you want to find:  ");
        Scanner sc = new Scanner(System.in);
        float num = sc.nextFloat();
        boolean found = false;

        for (float element : array) {
            if (element == num) {
                found = true;
            }
        }

        if (found) {
            System.out.println("Your number is present.");
        } else {
            System.out.println("Your number is not present.");
        }

        sc.close();
    }
}
