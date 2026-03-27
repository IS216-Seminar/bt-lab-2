package models;

public abstract class HangHoa {
    private String maHang;
    private String tenHang;
    private int soLuongTon;
    private double donGia;

    public HangHoa() {
        this.maHang = "";
        this.tenHang = "";
        this.soLuongTon = 0;
        this.donGia = 0;
    }

    public HangHoa(String maHang, String tenHang, int soLuongTon, double donGia) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.soLuongTon = soLuongTon;
        this.donGia = donGia;
    }

    public String getMaHang() { return maHang; }
    public void setMaHang(String maHang) { this.maHang = maHang; }

    public String getTenHang() { return tenHang; }
    public void setTenHang(String tenHang) { this.tenHang = tenHang; }

    public int getSoLuongTon() { return soLuongTon; }
    public void setSoLuongTon(int soLuongTon) { this.soLuongTon = soLuongTon; }

    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }

    protected abstract double getVAT();

    /** Tinh tien mua soLuongMua san pham, cap nhat ton kho */
    public double tinhTien(int soLuongMua) {
        int thucMua = Math.min(soLuongMua, soLuongTon);
        soLuongTon -= thucMua;
        return thucMua * donGia * (1 + getVAT());
    }

    public abstract String danhGia();

    public abstract void hienThiThongTin();
}
