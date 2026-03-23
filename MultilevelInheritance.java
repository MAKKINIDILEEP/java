// Method overloading — same name, different parameters
public class MethodOverloading {

    // add two ints
    int add(int a, int b) {
        return a + b;
    }

    // add three ints
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // add two doubles
    double add(double a, double b) {
        return a + b;
    }

    // concatenate strings
    String add(String a, String b) {
        return a + b;
    }

    public static void main(String[] args) {
        MethodOverloading m = new MethodOverloading();

        System.out.println("add(2, 3)          = " + m.add(2, 3));
        System.out.println("add(2, 3, 4)       = " + m.add(2, 3, 4));
        System.out.println("add(2.5, 3.5)      = " + m.add(2.5, 3.5));
        System.out.println("add(Hello, World)  = " + m.add("Hello ", "World"));
    }
}