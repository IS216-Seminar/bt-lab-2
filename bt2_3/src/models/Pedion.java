package models;

/** Robot xay dung, M = 20 kg, do linh hoat F (1 <= F <= 5).
 *  Nang luong: M*S + (F+1)*S/2
 */
public class Pedion extends Robot {
    private int F;

    public Pedion(int F) {
        super(20);
        this.F = Math.max(1, Math.min(5, F));
    }

    public int getF() { return F; }

    @Override
    public double tinhNangLuong(double S) {
        return M * S + (F + 1) * S / 2.0;
    }

    @Override
    public void hienThiThongTin(double S) {
        System.out.printf("Pedion    [M=%.0f kg, F=%d] - Nang luong su dung (S=%.0f km): %.2f%n",
                M, F, S, tinhNangLuong(S));
    }
}
