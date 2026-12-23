class Student{
    String name;   //property
    int age; //property
    int roll;   //property
    public void printinfo(){ //printinfo is a method here
        System.out.println(this.name);   //"this" is a keyword here to call the properties
        System.out.println(this.age);
        System.out.println(this.roll);
    }
}
public class class2 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "tulsi";
        s1.age = 20;
        s1.roll = 42;
        s1.printinfo();
        Student s2 = new Student();
        s2.name="utkarsh";
        s2.age = 21;
        s2.roll = 48;
           s2.printinfo();;//here calling the printinfo method
    }
}
