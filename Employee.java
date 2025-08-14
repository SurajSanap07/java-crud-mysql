package empjdbc;

public class Employee {
    int id;
    String name;
    String email;
    double salary;
    String department;

    public Employee(int id, String name, String email, double salary, String department) {
        this.id = id; this.name = name; this.email = email;
        this.salary = salary; this.department = department;
    }

    public String toString() {
        return id + " | " + name + " | " + email + " | " + salary + " | " + department;
    }
}
