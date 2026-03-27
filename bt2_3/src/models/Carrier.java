package models;

/** Robot van chuyen nang luong, M = 30 kg, kho nang luong E (50 <= E <= 100).
 *  Nang luong: M*S + 4*E*S
 */
public class Carrier extends Robot {
    private int E;

    public Carrier(int E) {
        super(30);
        this.E = Math.max(50, Math.min(100, E));
    }

    public int getE() { return E; }

    @Override
    public double tinhNangLuong(double S) {
        return M * S + 4.0 * E * S;
    }

    @Override
    public void hienThiThongTin(double S) {
        System.out.printf("Carrier   [M=%.0f kg, E=%d] - Nang luong su dung (S=%.0f km): %.2f%n",
                M, E, S, tinhNangLuong(S));
    }
}
