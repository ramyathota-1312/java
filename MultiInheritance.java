// Grandparent Class
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

// Parent Class (inherits Animal)
class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

// Child Class (inherits Dog)
class Puppy extends Dog {
    void weep() {
        System.out.println("Puppy is weeping");
    }
}

// Main Class
public class MultiInheritance {
    public static void main(String[] args) {
        Puppy p = new Puppy();

        // Calling methods from all three classes
        p.eat();   // From Animal
        p.bark();  // From Dog
        p.weep();  // From Puppy
    }
}