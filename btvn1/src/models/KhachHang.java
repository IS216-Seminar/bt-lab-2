package models;

import java.time.LocalDate;

public abstract class KhachHang {
    private String maKH;
    private String tenKH;
    private LocalDate ngayHoaDon;
    private double soLuong;
    private double donGia;

    public KhachHang() {
        this.maKH = "";
        this.tenKH = "";
        this.ngayHoaDon = LocalDate.now();
        this.soLuong = 0;
        this.donGia = 0;
    }

    public KhachHang(String maKH, String tenKH, LocalDate ngayHoaDon,
                     double soLuong, double donGia) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.ngayHoaDon = ngayHoaDon;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMaKH() { return maKH; }
    public void setMaKH(String maKH) { this.maKH = maKH; }

    public String getTenKH() { return tenKH; }
    public void setTenKH(String tenKH) { this.tenKH = tenKH; }

    public LocalDate getNgayHoaDon() { return ngayHoaDon; }
    public void setNgayHoaDon(LocalDate ngayHoaDon) { this.ngayHoaDon = ngayHoaDon; }

    public double getSoLuong() { return soLuong; }
    public void setSoLuong(double soLuong) { this.soLuong = soLuong; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }

    public abstract double tinhThanhTien();

    public abstract void hienThiThongTin();
}
