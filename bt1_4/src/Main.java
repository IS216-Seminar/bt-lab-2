import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import models.Xe;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Xe> dsXe = new ArrayList<>();

        System.out.println("Nhap danh sach xe (nhap ten chu xe rong de ket thuc):");
        while (true) {
            System.out.print("Ten chu xe: ");
            String ten = sc.nextLine().trim();
            if (ten.isEmpty()) break;
            System.out.print("Loai xe: ");
            String loai = sc.nextLine().trim();
            System.out.print("Tri gia xe: ");
            double triGia = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Dung tich xylanh (cc): ");
            double dungTich = Double.parseDouble(sc.nextLine().trim());
            dsXe.add(new Xe(ten, loai, triGia, dungTich));
        }

        if (dsXe.isEmpty()) {
            System.out.println("Danh sach xe trong.");
            sc.close();
            return;
        }

        System.out.println("\nBANG KE KHAI TIEN THUE:");
        System.out.printf("%-20s %-15s %15s %15s %15s%n",
                "Ten Chu Xe", "Loai Xe", "Tri Gia", "Dung Tich(cc)", "Thue Phai Dong");
        System.out.println("-".repeat(82));
        for (Xe x : dsXe) {
            System.out.println(x);
        }

        System.out.print("\nNhap ten chu xe can tim: ");
        String tenTim = sc.nextLine().trim();
        System.out.print("Nhap loai xe can tim: ");
        String loaiTim = sc.nextLine().trim();

        boolean found = false;
        for (Xe x : dsXe) {
            if (x.getTenChuXe().equalsIgnoreCase(tenTim)
                    && x.getLoaiXe().equalsIgnoreCase(loaiTim)) {
                System.out.printf("Thue phai dong: %.2f%n", x.tinhThue());
                found = true;
            }
        }
        if (!found) System.out.println("Khong tim thay xe phu hop.");
        sc.close();
    }
}
