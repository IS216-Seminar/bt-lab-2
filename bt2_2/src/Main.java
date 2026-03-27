import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import models.ChuyenNgoaiThanh;
import models.ChuyenNoiThanh;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        List<ChuyenNoiThanh> dsNoiThanh = new ArrayList<>();
        List<ChuyenNgoaiThanh> dsNgoaiThanh = new ArrayList<>();

        nhapNoiThanh(dsNoiThanh);
        nhapNgoaiThanh(dsNgoaiThanh);

        System.out.println("\nDANH SACH CHUYEN NOI THANH:");
        for (ChuyenNoiThanh c : dsNoiThanh) c.hienThiThongTin();

        System.out.println("\nDANH SACH CHUYEN NGOAI THANH:");
        for (ChuyenNgoaiThanh c : dsNgoaiThanh) c.hienThiThongTin();

        double tongNT = 0, tongNgT = 0;
        for (ChuyenNoiThanh c : dsNoiThanh) tongNT += c.getDoanhThu();
        for (ChuyenNgoaiThanh c : dsNgoaiThanh) tongNgT += c.getDoanhThu();
        System.out.printf("%nTong doanh thu noi thanh   : %.2f%n", tongNT);
        System.out.printf("Tong doanh thu ngoai thanh : %.2f%n", tongNgT);

        if (!dsNoiThanh.isEmpty()) {
            ChuyenNoiThanh maxNT = dsNoiThanh.get(0);
            for (ChuyenNoiThanh c : dsNoiThanh)
                if (c.getDoanhThu() > maxNT.getDoanhThu()) maxNT = c;
            System.out.println("\nChuyen noi thanh co doanh thu cao nhat:");
            maxNT.hienThiThongTin();
        }

        if (!dsNgoaiThanh.isEmpty()) {
            ChuyenNgoaiThanh maxNgT = dsNgoaiThanh.get(0);
            for (ChuyenNgoaiThanh c : dsNgoaiThanh)
                if (c.getDoanhThu() > maxNgT.getDoanhThu()) maxNgT = c;
            System.out.println("\nChuyen ngoai thanh co doanh thu cao nhat:");
            maxNgT.hienThiThongTin();
        }

        sc.close();
    }

    static void nhapNoiThanh(List<ChuyenNoiThanh> ds) {
        System.out.println("Nhap chuyen noi thanh (toi da 20, y/n de tiep tuc):");
        for (int i = 0; i < 20; i++) {
            System.out.print("Nhap chuyen noi thanh thu " + (i + 1) + "? (y/n): ");
            if (!sc.nextLine().trim().equalsIgnoreCase("y")) break;
            ChuyenNoiThanh c = new ChuyenNoiThanh();
            System.out.print("  Ma so: "); c.setMaSo(Integer.parseInt(sc.nextLine().trim()));
            System.out.print("  Ho ten tai xe: "); c.setHoTenTaiXe(sc.nextLine().trim());
            System.out.print("  So xe: "); c.setSoXe(sc.nextLine().trim());
            System.out.print("  Khoi luong hang hoa (kg): "); c.setKhoiLuongHangHoa(Double.parseDouble(sc.nextLine().trim()));
            System.out.print("  Quang duong (km): "); c.setQuangDuong(Double.parseDouble(sc.nextLine().trim()));
            System.out.print("  Doanh thu: "); c.setDoanhThu(Double.parseDouble(sc.nextLine().trim()));
            ds.add(c);
        }
    }

    static void nhapNgoaiThanh(List<ChuyenNgoaiThanh> ds) {
        System.out.println("\nNhap chuyen ngoai thanh (toi da 20, y/n de tiep tuc):");
        for (int i = 0; i < 20; i++) {
            System.out.print("Nhap chuyen ngoai thanh thu " + (i + 1) + "? (y/n): ");
            if (!sc.nextLine().trim().equalsIgnoreCase("y")) break;
            ChuyenNgoaiThanh c = new ChuyenNgoaiThanh();
            System.out.print("  Ma so: "); c.setMaSo(Integer.parseInt(sc.nextLine().trim()));
            System.out.print("  Ho ten tai xe: "); c.setHoTenTaiXe(sc.nextLine().trim());
            System.out.print("  So xe: "); c.setSoXe(sc.nextLine().trim());
            System.out.print("  Khoi luong hang hoa (kg): "); c.setKhoiLuongHangHoa(Double.parseDouble(sc.nextLine().trim()));
            System.out.print("  Noi den: "); c.setNoiDen(sc.nextLine().trim());
            System.out.print("  So ngay van chuyen: "); c.setSoNgayVanChuyen(Integer.parseInt(sc.nextLine().trim()));
            System.out.print("  Doanh thu: "); c.setDoanhThu(Double.parseDouble(sc.nextLine().trim()));
            ds.add(c);
        }
    }
}
