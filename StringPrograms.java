// Constructor overloading — multiple constructors with different parameters
public class ConstructorOverloading {

    String name;
    int age;
    String city;

    // Constructor 1 — only name
    ConstructorOverloading(String name) {
        this.name = name;
        this.age  = 0;
        this.city = "Unknown";
    }

    // Constructor 2 — name and age
    ConstructorOverloading(String name, int age) {
        this.name = name;
        this.age  = age;
        this.city = "Unknown";
    }

    // Constructor 3 — all fields
    ConstructorOverloading(String name, int age, String city) {
        this.name = name;
        this.age  = age;
        this.city = city;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", City: " + city);
    }

    public static void main(String[] args) {
        ConstructorOverloading c1 = new ConstructorOverloading("Alice");
        ConstructorOverloading c2 = new ConstructorOverloading("Bob", 25);
        ConstructorOverloading c3 = new ConstructorOverloading("Charlie", 23, "Chennai");

        c1.display();
        c2.display();
        c3.display();
    }
}