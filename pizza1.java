//wap to build pizza management system using packages
import java.util.*;
public class pizza1{
    String name;
    String type;
    int price;
    public void names(){
        System.out.println("pizza  Management");
        System.out.println(this.name);
        System.out.println(this.type);
        System.out.println(this.price);
    }}
     class pizza extends pizza1 {
        public static void main(String[] args){
            pizza pizza1 = new pizza();
            pizza1.name = "Dominos";
            pizza1.type = "small";
            pizza1.price = 500;
            pizza1.names();


        }

     }

