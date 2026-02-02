class Employee {
    double calculateBonus() {
        return 1000;
    }
}

class Developer extends Employee {
    double calculateBonus() {
        return 3000;
    }
}

class Manager extends Employee {
    double calculateBonus() {
        return 5000;
    }
}
class code39
{
    public static void main(String[] args) {
        Employee e1 = new Developer();
        Employee e2 = new Manager();

        System.out.println(e1.calculateBonus());
        System.out.println(e2.calculateBonus());
    }
}
