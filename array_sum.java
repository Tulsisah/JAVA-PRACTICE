//Create an array of 5 floats and calculate their sum.
import java.util.Scanner;
public class array_sum{
    public static void main(String[] args) {
        float[] arr1={10.2f,20.8f,30,3,4,2,1};
        float ans=0;
        for (int i=0;i< arr1.length;i++){
            ans += arr1[i];
        }
        System.out.println("sum of elements in an array is " + ans);

    }
}