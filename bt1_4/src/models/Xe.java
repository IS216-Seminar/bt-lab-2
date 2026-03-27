package models;

public class Xe {
    private String tenChuXe;
    private String loaiXe;
    private double triGia;
    private double dungTich;

    public Xe() {
        this.tenChuXe = "";
        this.loaiXe = "";
        this.triGia = 0;
        this.dungTich = 0;
    }

    public Xe(String tenChuXe, String loaiXe, double triGia, double dungTich) {
        this.tenChuXe = tenChuXe;
        this.loaiXe = loaiXe;
        this.triGia = triGia;
        this.dungTich = dungTich;
    }

    public String getTenChuXe() { return tenChuXe; }
    public void setTenChuXe(String tenChuXe) { this.tenChuXe = tenChuXe; }

    public String getLoaiXe() { return loaiXe; }
    public void setLoaiXe(String loaiXe) { this.loaiXe = loaiXe; }

    public double getTriGia() { return triGia; }
    public void setTriGia(double triGia) { this.triGia = triGia; }

    public double getDungTich() { return dungTich; }
    public void setDungTich(double dungTich) { this.dungTich = dungTich; }

    public double tinhThue() {
        if (dungTich < 100) {
            return triGia * 0.01;
        } else if (dungTich <= 175) {
            return triGia * 0.03;
        } else {
            return triGia * 0.05;
        }
    }

    @Override
    public String toString() {
        return String.format("%-20s %-15s %15.2f %15.2f %15.2f",
                tenChuXe, loaiXe, triGia, dungTich, tinhThue());
    }
}
