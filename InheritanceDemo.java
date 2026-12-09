
class Employee {

    String name;
    int salary;

    void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee {

    String language;

    void displayDeveloper() {
        displayEmployee();
        System.out.println("Language: " + language);
    }
}

public class InheritanceDemo {

    public static void main(String[] args) {

        Developer d = new Developer();

        d.name = "Rahul";
        d.salary = 40000;
        d.language = "Java";

        d.displayDeveloper();
    }
}
