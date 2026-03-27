import java.util.Scanner;
import models.Employee;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap thong tin nhan vien:");
        System.out.print("Ten: ");
        String name = sc.nextLine();
        System.out.print("Tuoi: ");
        int age = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Luong: ");
        double salary = Double.parseDouble(sc.nextLine().trim());

        Employee emp = new Employee(name, age, salary);
        System.out.println("\nThong tin nhan vien:");
        emp.show();

        emp.addSalary();
        System.out.println("Sau khi tang luong 10%:");
        emp.show();

        System.out.print("Nhap so tien tang luong them: ");
        float amount = Float.parseFloat(sc.nextLine().trim());
        emp.addSalary(amount);
        System.out.println("Sau khi tang luong them " + amount + ":");
        emp.show();

        sc.close();
    }
}
