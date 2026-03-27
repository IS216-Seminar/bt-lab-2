package models;

/** Hang dien may: VAT 10%.
 *  Danh gia "ban duoc" neu soLuongTon < 3.
 */
public class HangDienMay extends HangHoa {
    private String thuongHieu;
    private String loaiMay;
    private int thoiGianBaoHanh; // thang

    public HangDienMay() {
        super();
        this.thuongHieu = "";
        this.loaiMay = "";
        this.thoiGianBaoHanh = 0;
    }

    public HangDienMay(String maHang, String tenHang, int soLuongTon, double donGia,
                       String thuongHieu, String loaiMay, int thoiGianBaoHanh) {
        super(maHang, tenHang, soLuongTon, donGia);
        this.thuongHieu = thuongHieu;
        this.loaiMay = loaiMay;
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    public String getThuongHieu() { return thuongHieu; }
    public void setThuongHieu(String thuongHieu) { this.thuongHieu = thuongHieu; }

    public String getLoaiMay() { return loaiMay; }
    public void setLoaiMay(String loaiMay) { this.loaiMay = loaiMay; }

    public int getThoiGianBaoHanh() { return thoiGianBaoHanh; }
    public void setThoiGianBaoHanh(int thoiGianBaoHanh) { this.thoiGianBaoHanh = thoiGianBaoHanh; }

    @Override
    protected double getVAT() { return 0.10; }

    @Override
    public String danhGia() {
        return (getSoLuongTon() < 3) ? "ban duoc" : "";
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf("[DienMay]  Ma: %-8s | Ten: %-15s | Ton: %3d | DonGia: %10.2f | ThuongHieu: %-10s | Loai: %-12s | BaoHanh: %2d thang | DanhGia: %s%n",
                getMaHang(), getTenHang(), getSoLuongTon(), getDonGia(),
                thuongHieu, loaiMay, thoiGianBaoHanh, danhGia());
    }
}
