class Employee {

    int id;
    String name;
    String department;
    double salary;

    
    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    
    Employee(int id, String name) {
        this(id, name, "Unassigned", 0.0);
    }

    
    Employee(int id) {
        this(id, "Unknown", "Unassigned", 0.0);
    }

    void display() {
        System.out.println(id + " " + name + " " + department + " " + salary);
    }
}


public class EmployeeRunner {
    public static void main(String[] args) {

        Employee e1 = new Employee(1, "Harsh", "IT", 50000);
        Employee e2 = new Employee(2, "Amit");
        Employee e3 = new Employee(3);

        e1.display();
        e2.display();
        e3.display();
    }
}
