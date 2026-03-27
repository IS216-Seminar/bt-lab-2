package models;

public class ChuyenNgoaiThanh extends ChuyenXe {
    private String noiDen;
    private int soNgayVanChuyen;

    public ChuyenNgoaiThanh() {
        super();
        this.noiDen = "";
        this.soNgayVanChuyen = 0;
    }

    public ChuyenNgoaiThanh(int maSo, String hoTenTaiXe, String soXe,
                             double khoiLuongHangHoa, String noiDen,
                             int soNgayVanChuyen, double doanhThu) {
        super(maSo, hoTenTaiXe, soXe, khoiLuongHangHoa, doanhThu);
        this.noiDen = noiDen;
        this.soNgayVanChuyen = soNgayVanChuyen;
    }

    public String getNoiDen() { return noiDen; }
    public void setNoiDen(String noiDen) { this.noiDen = noiDen; }

    public int getSoNgayVanChuyen() { return soNgayVanChuyen; }
    public void setSoNgayVanChuyen(int soNgayVanChuyen) { this.soNgayVanChuyen = soNgayVanChuyen; }

    @Override
    public void hienThiThongTin() {
        System.out.printf("[NgoaiThanh] Ma: %d | TaiXe: %s | SoXe: %s | HangHoa: %.1fkg | NoiDen: %s | SoNgay: %d | DoanhThu: %.2f%n",
                getMaSo(), getHoTenTaiXe(), getSoXe(),
                getKhoiLuongHangHoa(), noiDen, soNgayVanChuyen, getDoanhThu());
    }
}
