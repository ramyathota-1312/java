// First Interface
interface Father {
    void showFather();
}

// Second Interface
interface Mother {
    void showMother();
}

// Child class implementing both interfaces
class Child implements Father, Mother {

    public void showFather() {
        System.out.println("This is Father method");
    }

    public void showMother() {
        System.out.println("This is Mother method");
    }
}

// Main class
public class MultipleInheritance {
    public static void main(String[] args) {
        Child obj = new Child();

        obj.showFather();
        obj.showMother();
    }
}