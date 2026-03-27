package models;

public class Employee extends Person {
    private double salary;

    public Employee() {
        super();
        this.salary = 0;
    }

    public Employee(String name, int age, double salary) {
        super(name, age);
        this.salary = salary;
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    /** Tang luong mac dinh 10% */
    public void addSalary() {
        this.salary *= 1.10;
    }

    /** Tang luong theo so tien cu the */
    public void addSalary(float amount) {
        this.salary += amount;
    }

    @Override
    public void show() {
        System.out.printf("Employee[Name=%s, Age=%d, Salary=%.2f]%n",
                getName(), getAge(), salary);
    }
}
