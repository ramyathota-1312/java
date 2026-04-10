class Employee {

    double salary = 20000;

    double calculateSalary() {
        return salary;
    }
}

class Manager extends Employee {

    double calculateSalary() {
        double bonus = 0.2 * salary;
        return salary + bonus;
    }
}

public class Test {
    public static void main(String args[]) {

        Employee e = new Manager();
        System.out.println(e.calculateSalary());
    }
}
