package models;

public class ChuyenNoiThanh extends ChuyenXe {
    private double quangDuong;

    public ChuyenNoiThanh() {
        super();
        this.quangDuong = 0;
    }

    public ChuyenNoiThanh(int maSo, String hoTenTaiXe, String soXe,
                          double khoiLuongHangHoa, double quangDuong, double doanhThu) {
        super(maSo, hoTenTaiXe, soXe, khoiLuongHangHoa, doanhThu);
        this.quangDuong = quangDuong;
    }

    public double getQuangDuong() { return quangDuong; }
    public void setQuangDuong(double quangDuong) { this.quangDuong = quangDuong; }

    @Override
    public void hienThiThongTin() {
        System.out.printf("[NoiThanh] Ma: %d | TaiXe: %s | SoXe: %s | HangHoa: %.1fkg | QuangDuong: %.1fkm | DoanhThu: %.2f%n",
                getMaSo(), getHoTenTaiXe(), getSoXe(),
                getKhoiLuongHangHoa(), quangDuong, getDoanhThu());
    }
}
