package models;

public abstract class Robot {
    protected double M;

    public Robot(double M) {
        this.M = M;
    }

    public double getM() { return M; }

    public abstract double tinhNangLuong(double S);

    public abstract void hienThiThongTin(double S);
}
