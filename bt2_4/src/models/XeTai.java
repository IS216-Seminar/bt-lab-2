package models;

/** Xe tai: 100km tieu thu 20 lit xang; cu cho them 100kg hang thi tieu them 1 lit/100km */
public class XeTai extends XeCoGioi {

    @Override
    public boolean chay(double quangDuong) {
        double mucTieu = (20.0 + (hang / 100.0) * 1.0) * quangDuong / 100.0;
        if (mucTieu > xang) {
            System.out.printf("[XeTai] Het xang! Can %.2f lit, chi con %.2f lit.%n", mucTieu, xang);
            xang = 0;
            return true;
        }
        xang -= mucTieu;
        System.out.printf("[XeTai] Da chay %.1f km, tieu thu %.2f lit. Con lai: %.2f lit.%n",
                quangDuong, mucTieu, xang);
        return false;
    }
}
