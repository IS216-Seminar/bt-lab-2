import java.util.Scanner;
import models.SinhVien;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinhVien[] svArr = new SinhVien[3];
        String[] labels = {"sv1", "sv2", "sv3"};

        for (int i = 0; i < 3; i++) {
            System.out.println("Nhap thong tin " + labels[i] + ":");
            svArr[i] = new SinhVien();
            System.out.print("  Ma sinh vien: ");
            svArr[i].setMaSv(sc.nextInt());
            sc.nextLine();
            System.out.print("  Ho ten: ");
            svArr[i].setHoTen(sc.nextLine());
            System.out.print("  Diem LT (0-10): ");
            svArr[i].setDiemLT(sc.nextDouble());
            System.out.print("  Diem TH (0-10): ");
            svArr[i].setDiemTH(sc.nextDouble());
            sc.nextLine();
        }

        System.out.println("\nDANH SACH SINH VIEN:");
        System.out.printf("%-6s %-20s %-10s %-10s %-10s%n",
                "MaSV", "Ho Ten", "Diem LT", "Diem TH", "Diem TB");
        System.out.println("-".repeat(60));
        for (SinhVien sv : svArr) {
            System.out.println(sv);
        }
        sc.close();
    }
}
