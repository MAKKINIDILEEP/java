// Multiple Inheritance using interfaces
// Java doesn't allow multiple class inheritance — use interfaces instead
public class MultipleInheritance {

    interface Flyable {
        void fly();
    }

    interface Swimmable {
        void swim();
    }

    // Duck implements both interfaces = multiple inheritance
    static class Duck implements Flyable, Swimmable {
        public void fly()  { System.out.println("Duck flies"); }
        public void swim() { System.out.println("Duck swims"); }
        public void quack(){ System.out.println("Duck quacks"); }
    }

    public static void main(String[] args) {
        Duck d = new Duck();
        d.fly();
        d.swim();
        d.quack();
    }
}