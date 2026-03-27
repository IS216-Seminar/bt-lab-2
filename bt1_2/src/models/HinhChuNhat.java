package models;

public class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;

    public HinhChuNhat() {
        this.chieuDai = 0;
        this.chieuRong = 0;
    }

    public HinhChuNhat(double chieuDai, double chieuRong) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    public double getDai() {
        return this.chieuDai;
    }

    public double getRong() {
        return this.chieuRong;
    }

    public void setDai(double dai) {
        this.chieuDai = dai;
    }

    public void setRong(double rong) {
        this.chieuRong = rong;
    }

    public double tinhDienTich() {
        return this.chieuDai * this.chieuRong;
    }

    public double tinhChuVi() {
        return (this.chieuDai + this.chieuRong) * 2;
    }

    @Override
    public String toString() {
        return String.format("HinhChuNhat[Dai=%.2f, Rong=%.2f, DienTich=%.2f, ChuVi=%.2f]",
                chieuDai, chieuRong, tinhDienTich(), tinhChuVi());
    }
}