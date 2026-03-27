package models;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Hang gia dung: VAT 10%.
 *  Danh gia "ban cham" neu soLuongTon > 10 va thoi gian luu > 20 ngay.
 */
public class HangGiaDung extends HangHoa {
    private String nhaSanXuat;
    private LocalDate ngayNhap;
    private String loai;

    public HangGiaDung() {
        super();
        this.nhaSanXuat = "";
        this.ngayNhap = LocalDate.now();
        this.loai = "";
    }

    public HangGiaDung(String maHang, String tenHang, int soLuongTon, double donGia,
                       String nhaSanXuat, LocalDate ngayNhap, String loai) {
        super(maHang, tenHang, soLuongTon, donGia);
        this.nhaSanXuat = nhaSanXuat;
        this.ngayNhap = ngayNhap;
        this.loai = loai;
    }

    public String getNhaSanXuat() { return nhaSanXuat; }
    public void setNhaSanXuat(String nhaSanXuat) { this.nhaSanXuat = nhaSanXuat; }

    public LocalDate getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(LocalDate ngayNhap) { this.ngayNhap = ngayNhap; }

    public String getLoai() { return loai; }
    public void setLoai(String loai) { this.loai = loai; }

    @Override
    protected double getVAT() { return 0.10; }

    @Override
    public String danhGia() {
        long soNgayLuu = ChronoUnit.DAYS.between(ngayNhap, LocalDate.now());
        if (getSoLuongTon() > 10 && soNgayLuu > 20) return "ban cham";
        return "";
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf("[GiaDung]  Ma: %-8s | Ten: %-15s | Ton: %3d | DonGia: %10.2f | NSX: %-12s | NgayNhap: %s | Loai: %-10s | DanhGia: %s%n",
                getMaHang(), getTenHang(), getSoLuongTon(), getDonGia(),
                nhaSanXuat, ngayNhap, loai, danhGia());
    }
}
