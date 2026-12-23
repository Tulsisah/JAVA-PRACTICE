 class pen {
    String color;//properties
    String type; //[roperty
    String brand;
    public void write(){
        System.out.println("writing class code");
    }
    public void printcolor(){
         System.out.println(this.color);
         System.out.println(this.type);  //here this is a keyword
     }
}
 /*public class oops{
    pen1.color = "blue";
    pen1.type = "ballpen";
    pen1.brand = "cello";*/
public class class1 {
    public static void main(String[] args) {
       pen pen1 = new pen();
       pen1.color = "blue"; //we use dot to use properties
       pen1.type= "gel";
       pen pen2 = new pen();
       pen2.color = "black";
       pen2.type= "ballpen";
       pen1.write();
        System.out.println("the colour and type of pen1 is :");
       pen1.printcolor();
        System.out.println("the colour and type of pen2 is :");
       pen2.printcolor();
    }
}
//this code is absolutely right....