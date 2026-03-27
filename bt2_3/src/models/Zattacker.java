package models;

/** Robot tan cong, M = 50 kg, suc manh P (20 <= P <= 30).
 *  Nang luong: M*S + P*P*S
 */
public class Zattacker extends Robot {
    private int P;

    public Zattacker(int P) {
        super(50);
        this.P = Math.max(20, Math.min(30, P));
    }

    public int getP() { return P; }

    @Override
    public double tinhNangLuong(double S) {
        return M * S + (double) P * P * S;
    }

    @Override
    public void hienThiThongTin(double S) {
        System.out.printf("Zattacker [M=%.0f kg, P=%d] - Nang luong su dung (S=%.0f km): %.2f%n",
                M, P, S, tinhNangLuong(S));
    }
}
