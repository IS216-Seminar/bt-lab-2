package models;

import java.time.LocalDate;

/**
 * Khach hang sinh hoat.
 * Thanh tien:
 *   - SoLuong <= DinhMuc  : SoLuong * DonGia
 *   - SoLuong >  DinhMuc  : DinhMuc * DonGia + (SoLuong - DinhMuc) * DonGia * 2
 */
public class SinhHoat extends KhachHang {
    private double dinhMuc;

    public SinhHoat() {
        super();
        this.dinhMuc = 0;
    }

    public SinhHoat(String maKH, String tenKH, LocalDate ngayHoaDon,
                    double soLuong, double donGia, double dinhMuc) {
        super(maKH, tenKH, ngayHoaDon, soLuong, donGia);
        this.dinhMuc = dinhMuc;
    }

    public double getDinhMuc() { return dinhMuc; }
    public void setDinhMuc(double dinhMuc) { this.dinhMuc = dinhMuc; }

    @Override
    public double tinhThanhTien() {
        if (getSoLuong() <= dinhMuc) {
            return getSoLuong() * getDonGia();
        }
        return dinhMuc * getDonGia() + (getSoLuong() - dinhMuc) * getDonGia() * 2;
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf("[SinhHoat] Ma: %-8s | Ten: %-15s | Ngay: %s | SL: %6.1f | DG: %8.2f | DinhMuc: %6.1f | ThanhTien: %10.2f%n",
                getMaKH(), getTenKH(), getNgayHoaDon(),
                getSoLuong(), getDonGia(), dinhMuc, tinhThanhTien());
    }
}
