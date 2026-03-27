import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import models.KhachHang;
import models.KinhDoanh;
import models.SanXuat;
import models.SinhHoat;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        List<KhachHang> dsKH = new ArrayList<>();
        nhapDanhSach(dsKH);

        System.out.print("\nNhap thang xuat hoa don (MM): ");
        int thang = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap nam xuat hoa don (YYYY): ");
        int nam = Integer.parseInt(sc.nextLine().trim());
        xuatHoaDon(dsKH, thang, nam);

        sc.close();
    }

    static void nhapDanhSach(List<KhachHang> ds) {
        System.out.println("Nhap khach hang (nhap Ma KH rong de ket thuc):");
        while (true) {
            System.out.print("Ma KH: ");
            String ma = sc.nextLine().trim();
            if (ma.isEmpty()) break;

            System.out.print("Ten KH: ");
            String ten = sc.nextLine().trim();

            // Xac dinh loai bat buoc neu da co khach hang cung ma+ten
            String loaiBatBuoc = null;
            for (KhachHang kh : ds) {
                if (kh.getMaKH().equals(ma) && kh.getTenKH().equals(ten)) {
                    if (kh instanceof SinhHoat) loaiBatBuoc = "1";
                    else if (kh instanceof KinhDoanh) loaiBatBuoc = "2";
                    else loaiBatBuoc = "3";
                    break;
                }
            }

            System.out.print("Ngay hoa don (dd/MM/yyyy): ");
            LocalDate ngay = LocalDate.parse(sc.nextLine().trim(), fmt);

            // Kiem tra trung ngay hoa don cho cung ma+ten
            boolean trungNgay = false;
            for (KhachHang kh : ds) {
                if (kh.getMaKH().equals(ma) && kh.getTenKH().equals(ten)
                        && kh.getNgayHoaDon().equals(ngay)) {
                    System.out.println("Hoa don cung ma, ten va ngay da ton tai. Bo qua.");
                    trungNgay = true;
                    break;
                }
            }
            if (trungNgay) continue;

            int loai;
            if (loaiBatBuoc != null) {
                loai = Integer.parseInt(loaiBatBuoc);
                System.out.println("Loai dien (bat buoc cung loai truoc): " + loai);
            } else {
                System.out.print("Loai dien (1=Sinh hoat, 2=Kinh doanh, 3=San xuat): ");
                loai = Integer.parseInt(sc.nextLine().trim());
            }

            System.out.print("So luong dien: ");
            double soLuong = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Don gia: ");
            double donGia = Double.parseDouble(sc.nextLine().trim());

            switch (loai) {
                case 1:
                    System.out.print("Dinh muc: ");
                    double dinhMuc = Double.parseDouble(sc.nextLine().trim());
                    ds.add(new SinhHoat(ma, ten, ngay, soLuong, donGia, dinhMuc));
                    break;
                case 2:
                    ds.add(new KinhDoanh(ma, ten, ngay, soLuong, donGia));
                    break;
                case 3:
                    System.out.print("Loai dien (2 pha / 3 pha, nhap 2 hoac 3): ");
                    int loaiPha = Integer.parseInt(sc.nextLine().trim());
                    ds.add(new SanXuat(ma, ten, ngay, soLuong, donGia, loaiPha));
                    break;
                default:
                    System.out.println("Loai khong hop le, bo qua.");
            }
        }
    }

    static void xuatHoaDon(List<KhachHang> ds, int thang, int nam) {
        System.out.printf("%nHOA DON THANG %02d/%04d:%n", thang, nam);
        System.out.printf("%-10s %-15s %12s %15s%n",
                "Ma KH", "Ten KH", "So Luong", "Thanh Tien");
        System.out.println("-".repeat(55));
        for (KhachHang kh : ds) {
            if (kh.getNgayHoaDon().getMonthValue() == thang
                    && kh.getNgayHoaDon().getYear() == nam) {
                System.out.printf("%-10s %-15s %12.2f %15.2f%n",
                        kh.getMaKH(), kh.getTenKH(),
                        kh.getSoLuong(), kh.tinhThanhTien());
            }
        }
    }
}
