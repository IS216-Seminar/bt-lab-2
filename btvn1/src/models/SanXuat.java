package models;

import java.time.LocalDate;

/**
 * Khach hang san xuat.
 * Thanh tien = SoLuong * DonGia, giam % neu vuot nguong:
 *   - 2 pha: giam 2% khi SoLuong > 200
 *   - 3 pha: giam 3% khi SoLuong > 150
 */
public class SanXuat extends KhachHang {
    private int loaiDien; // 2 hoac 3

    public SanXuat() {
        super();
        this.loaiDien = 2;
    }

    public SanXuat(String maKH, String tenKH, LocalDate ngayHoaDon,
                   double soLuong, double donGia, int loaiDien) {
        super(maKH, tenKH, ngayHoaDon, soLuong, donGia);
        this.loaiDien = loaiDien;
    }

    public int getLoaiDien() { return loaiDien; }
    public void setLoaiDien(int loaiDien) { this.loaiDien = loaiDien; }

    @Override
    public double tinhThanhTien() {
        double base = getSoLuong() * getDonGia();
        if (loaiDien == 2 && getSoLuong() > 200) return base * 0.98;
        if (loaiDien == 3 && getSoLuong() > 150) return base * 0.97;
        return base;
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf("[SanXuat]  Ma: %-8s | Ten: %-15s | Ngay: %s | SL: %6.1f | DG: %8.2f | %d pha | ThanhTien: %10.2f%n",
                getMaKH(), getTenKH(), getNgayHoaDon(),
                getSoLuong(), getDonGia(), loaiDien, tinhThanhTien());
    }
}
