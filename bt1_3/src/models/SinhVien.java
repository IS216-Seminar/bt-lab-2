package models;

public class SinhVien {
    private int maSv;
    private String hoTen;
    private double diemLT;
    private double diemTH;

    public SinhVien() {
        this.maSv = 0;
        this.hoTen = "";
        this.diemLT = 0;
        this.diemTH = 0;
    }

    public SinhVien(int maSv, String hoTen, double diemLT, double diemTH) {
        this.maSv = maSv;
        this.hoTen = hoTen;
        setDiemLT(diemLT);
        setDiemTH(diemTH);
    }

    public int getMaSv() { return maSv; }
    public void setMaSv(int maSv) { this.maSv = maSv; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public double getDiemLT() { return diemLT; }
    public void setDiemLT(double diemLT) {
        this.diemLT = Math.max(0, Math.min(10, diemLT));
    }

    public double getDiemTH() { return diemTH; }
    public void setDiemTH(double diemTH) {
        this.diemTH = Math.max(0, Math.min(10, diemTH));
    }

    public double tinhDiemTB() {
        return (diemLT + diemTH) / 2.0;
    }

    @Override
    public String toString() {
        return String.format("%-6d %-20s %-10.2f %-10.2f %-10.2f",
                maSv, hoTen, diemLT, diemTH, tinhDiemTB());
    }
}
