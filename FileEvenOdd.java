// Multilevel Inheritance: Animal -> Animal -> Dog -> Puppy
public class MultilevelInheritance {

    // Level 1
    static class Animal {
        void eat() { System.out.println("Animal eats"); }
    }

    // Level 2 — inherits Animal
    static class Dog extends Animal {
        void bark() { System.out.println("Dog barks"); }
    }

    // Level 3 — inherits Dog (and Animal through Dog)
    static class Puppy extends Dog {
        void weep() { System.out.println("Puppy weeps"); }
    }

    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();   // from Animal
        p.bark();  // from Dog
        p.weep();  // own method
    }
}