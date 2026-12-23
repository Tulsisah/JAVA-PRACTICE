import java.util.Scanner;

    public class addition {
        public static void main(String[] args){
            Scanner sc = new Scanner (System.in);
            System.out.println("enter first number:");
            float num1 = sc.nextInt();
            System.out.println("Enter the second number:");
            float num2 = sc.nextInt();
            float num3 = num1 + num2;
            System.out.println("the addition of two no is "+num3);

        }
    }

