package models;

public abstract class ChuyenXe {
    private int maSo;
    private String hoTenTaiXe;
    private String soXe;
    private double khoiLuongHangHoa;
    private double doanhThu;

    public ChuyenXe() {
        this.maSo = 0;
        this.hoTenTaiXe = "";
        this.soXe = "";
        this.khoiLuongHangHoa = 0;
        this.doanhThu = 0;
    }

    public ChuyenXe(int maSo, String hoTenTaiXe, String soXe,
                    double khoiLuongHangHoa, double doanhThu) {
        this.maSo = maSo;
        this.hoTenTaiXe = hoTenTaiXe;
        this.soXe = soXe;
        this.khoiLuongHangHoa = khoiLuongHangHoa;
        this.doanhThu = doanhThu;
    }

    public int getMaSo() { return maSo; }
    public void setMaSo(int maSo) { this.maSo = maSo; }

    public String getHoTenTaiXe() { return hoTenTaiXe; }
    public void setHoTenTaiXe(String hoTenTaiXe) { this.hoTenTaiXe = hoTenTaiXe; }

    public String getSoXe() { return soXe; }
    public void setSoXe(String soXe) { this.soXe = soXe; }

    public double getKhoiLuongHangHoa() { return khoiLuongHangHoa; }
    public void setKhoiLuongHangHoa(double khoiLuongHangHoa) { this.khoiLuongHangHoa = khoiLuongHangHoa; }

    public double getDoanhThu() { return doanhThu; }
    public void setDoanhThu(double doanhThu) { this.doanhThu = doanhThu; }

    public abstract void hienThiThongTin();
}
