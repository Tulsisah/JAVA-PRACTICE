public class overloading {
    public void display(String value) {
        System.out.println("String value: " + value);
    }

    public void display(int value) {
        System.out.println("Integer value: " + value);
    }

    public static void main(String[] args) {
        overloading example = new overloading();
        example.display("Hello, I am Tulsi Sah");
        example.display(42);
    }
}


/*abstract class shape {
    abstract double area();

    class circle extends shape {
        public int radius;

        public circle(double radius) {
            this.radius = radius;
            double area () {
                return math.pi * radius * radius;
                class rectangle extends shape {
                    private double width;
                    private double height;

                    public rectangle(double width, double height) {
                        this.width = width;
                        this.height = height;
                        double area () {
                            return width * height;
                        }
                    }

                    public class shapedemo {
                        public static void main(String[] args) {
                            shape circle = new circle(5);
                            shape rectangle = new rectangle(4, 6);
                            System.out.println("circle area" + circle area());
                            System.out.println("rectangle area" + rectangle area());
                        }
                    }
                }
            }
        }
    }
}*/
