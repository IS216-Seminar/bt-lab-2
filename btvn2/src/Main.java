import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import models.HangDienMay;
import models.HangGiaDung;
import models.HangHoa;
import models.HangThucPham;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        List<HangHoa> ds = new ArrayList<>();
        nhapHangHoa(ds);

        // Xuat muc do danh gia
        System.out.println("\nMUC DO DANH GIA HANG HOA:");
        System.out.printf("%-10s %-15s %12s  %s%n",
                "Ma Hang", "Ten Hang", "So Luong Ton", "Muc Do Danh Gia");
        System.out.println("-".repeat(60));
        for (HangHoa h : ds) {
            String dg = h.danhGia();
            System.out.printf("%-10s %-15s %12d  %s%n",
                    h.getMaHang(), h.getTenHang(), h.getSoLuongTon(),
                    dg.isEmpty() ? "khong danh gia" : dg);
        }

        // Thuong hieu dien may ban duoc
        System.out.println("\nTHUONG HIEU DIEN MAY BAN DUOC:");
        System.out.printf("%-15s %-15s %-15s%n", "Thuong Hieu", "Ten Hang", "Loai Hang");
        System.out.println("-".repeat(48));
        for (HangHoa h : ds) {
            if (h instanceof HangDienMay) {
                HangDienMay dm = (HangDienMay) h;
                if ("ban duoc".equals(dm.danhGia())) {
                    System.out.printf("%-15s %-15s %-15s%n",
                            dm.getThuongHieu(), dm.getTenHang(), dm.getLoaiMay());
                }
            }
        }

        sc.close();
    }

    static void nhapHangHoa(List<HangHoa> ds) {
        System.out.println("Nhap hang hoa (nhap Ma hang rong de ket thuc):");
        while (true) {
            System.out.print("Ma hang: ");
            String ma = sc.nextLine().trim();
            if (ma.isEmpty()) break;

            // Kiem tra ma hang trung
            boolean trung = false;
            for (HangHoa h : ds) {
                if (h.getMaHang().equals(ma)) {
                    System.out.println("Ma hang da ton tai. Vui long nhap ma khac.");
                    trung = true;
                    break;
                }
            }
            if (trung) continue;

            System.out.print("Ten hang: ");
            String ten = sc.nextLine().trim();
            System.out.print("So luong ton: ");
            int soLuong = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Don gia: ");
            double donGia = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Loai hang (1=Dien may, 2=Thuc pham, 3=Gia dung): ");
            int loai = Integer.parseInt(sc.nextLine().trim());

            switch (loai) {
                case 1: {
                    System.out.print("Thuong hieu: ");
                    String thuongHieu = sc.nextLine().trim();
                    System.out.print("Loai may (laptop/dien thoai/may lanh...): ");
                    String loaiMay = sc.nextLine().trim();
                    System.out.print("Thoi gian bao hanh (thang): ");
                    int baoHanh = Integer.parseInt(sc.nextLine().trim());
                    ds.add(new HangDienMay(ma, ten, soLuong, donGia, thuongHieu, loaiMay, baoHanh));
                    break;
                }
                case 2: {
                    System.out.print("Ngay san xuat (dd/MM/yyyy): ");
                    LocalDate ngaySX = LocalDate.parse(sc.nextLine().trim(), fmt);
                    System.out.print("Ngay het han (dd/MM/yyyy): ");
                    LocalDate ngayHH = LocalDate.parse(sc.nextLine().trim(), fmt);
                    System.out.print("Nha cung cap: ");
                    String ncc = sc.nextLine().trim();
                    ds.add(new HangThucPham(ma, ten, soLuong, donGia, ngaySX, ngayHH, ncc));
                    break;
                }
                case 3: {
                    System.out.print("Nha san xuat: ");
                    String nsx = sc.nextLine().trim();
                    System.out.print("Ngay nhap vao sieu thi (dd/MM/yyyy): ");
                    LocalDate ngayNhap = LocalDate.parse(sc.nextLine().trim(), fmt);
                    System.out.print("Loai (ly/chen/noi...): ");
                    String loaiGD = sc.nextLine().trim();
                    ds.add(new HangGiaDung(ma, ten, soLuong, donGia, nsx, ngayNhap, loaiGD));
                    break;
                }
                default:
                    System.out.println("Loai khong hop le, bo qua.");
                    continue;
            }
            System.out.println("Da them: " + ten);
        }
    }
}
