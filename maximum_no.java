import java.util.Scanner;
public class  maximum_no {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number:");
        float num1 = sc.nextInt();
        System.out.print("Enter second number:");
        float num2 = sc.nextInt();
        System.out.print("Enter third number");
        float num3 = sc.nextInt();
        if (((num1>num2) && (num1>num3))==true){
            System.out.print("number first is maximum" + num1);
        } else if (((num2 >num1) && (num2>num3))==true) {
            System.out.print("Second num. is maximum:" + num2);
        } else if (((num3 >num2) && (num3>num1))==true) {
            System.out.print(" Third number is maximum: " + num3);
        } else {
            System.out.println(" invalid number");
        }

    }}
