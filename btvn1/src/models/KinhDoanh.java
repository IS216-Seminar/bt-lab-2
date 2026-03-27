package models;

import java.time.LocalDate;

/**
 * Khach hang kinh doanh.
 * Thanh tien:
 *   - SoLuong <= 400 : SoLuong * DonGia
 *   - SoLuong >  400 : 400 * DonGia + (SoLuong - 400) * DonGia * 1.05
 */
public class KinhDoanh extends KhachHang {

    public KinhDoanh() {
        super();
    }

    public KinhDoanh(String maKH, String tenKH, LocalDate ngayHoaDon,
                     double soLuong, double donGia) {
        super(maKH, tenKH, ngayHoaDon, soLuong, donGia);
    }

    @Override
    public double tinhThanhTien() {
        if (getSoLuong() <= 400) {
            return getSoLuong() * getDonGia();
        }
        return 400 * getDonGia() + (getSoLuong() - 400) * getDonGia() * 1.05;
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf("[KinhDoanh] Ma: %-8s | Ten: %-15s | Ngay: %s | SL: %6.1f | DG: %8.2f | ThanhTien: %10.2f%n",
                getMaKH(), getTenKH(), getNgayHoaDon(),
                getSoLuong(), getDonGia(), tinhThanhTien());
    }
}
