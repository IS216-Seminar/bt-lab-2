package models;

import java.time.LocalDate;

/** Hang thuc pham: VAT 5%.
 *  Ngay het han phai >= ngay san xuat.
 *  Danh gia "kho ban" neu da het han va soLuongTon > 2.
 */
public class HangThucPham extends HangHoa {
    private LocalDate ngaySX;
    private LocalDate ngayHetHan;
    private String nhaCungCap;

    public HangThucPham() {
        super();
        this.ngaySX = LocalDate.now();
        this.ngayHetHan = LocalDate.now();
        this.nhaCungCap = "";
    }

    public HangThucPham(String maHang, String tenHang, int soLuongTon, double donGia,
                        LocalDate ngaySX, LocalDate ngayHetHan, String nhaCungCap) {
        super(maHang, tenHang, soLuongTon, donGia);
        this.ngaySX = ngaySX;
        this.ngayHetHan = ngayHetHan.isBefore(ngaySX) ? ngaySX : ngayHetHan;
        this.nhaCungCap = nhaCungCap;
    }

    public LocalDate getNgaySX() { return ngaySX; }
    public void setNgaySX(LocalDate ngaySX) { this.ngaySX = ngaySX; }

    public LocalDate getNgayHetHan() { return ngayHetHan; }
    public void setNgayHetHan(LocalDate ngayHetHan) {
        this.ngayHetHan = ngayHetHan.isBefore(ngaySX) ? ngaySX : ngayHetHan;
    }

    public String getNhaCungCap() { return nhaCungCap; }
    public void setNhaCungCap(String nhaCungCap) { this.nhaCungCap = nhaCungCap; }

    @Override
    protected double getVAT() { return 0.05; }

    @Override
    public String danhGia() {
        if (LocalDate.now().isAfter(ngayHetHan) && getSoLuongTon() > 2) return "kho ban";
        return "";
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf("[ThucPham] Ma: %-8s | Ten: %-15s | Ton: %3d | DonGia: %10.2f | NSX: %s | HSD: %s | NCC: %-12s | DanhGia: %s%n",
                getMaHang(), getTenHang(), getSoLuongTon(), getDonGia(),
                ngaySX, ngayHetHan, nhaCungCap, danhGia());
    }
}
