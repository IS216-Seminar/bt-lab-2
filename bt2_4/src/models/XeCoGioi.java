package models;

public abstract class XeCoGioi {
    protected double xang;
    protected double hang;

    public XeCoGioi() {
        this.xang = 0;
        this.hang = 0;
    }

    public double getXang() { return xang; }
    public double getHang() { return hang; }

    public void themHang(double luong) {
        this.hang += luong;
    }

    public void botHang(double luong) {
        this.hang = Math.max(0, this.hang - luong);
    }

    public void doXang(double luong) {
        this.xang += luong;
    }

    /** Cho xe chay mot quang duong, tra ve true neu het xang */
    public abstract boolean chay(double quangDuong);

    public boolean hetXang() {
        return this.xang <= 0;
    }

    public double luongXangCon() {
        return this.xang;
    }
}
