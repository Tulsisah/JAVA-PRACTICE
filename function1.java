import java.util.*;
public class function1{
    public static void print_MyName(String name){
        System.out.println(name);
        return;
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the name u want to call");
        String name = sc.next();
        print_MyName(name);
    }
}