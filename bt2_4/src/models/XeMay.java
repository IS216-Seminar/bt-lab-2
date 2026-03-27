package models;

/** Xe may: 100km tieu thu 2 lit xang; cu cho them 10kg hang thi tieu them 0.1 lit/100km */
public class XeMay extends XeCoGioi {

    @Override
    public boolean chay(double quangDuong) {
        double mucTieu = (2.0 + (hang / 10.0) * 0.1) * quangDuong / 100.0;
        if (mucTieu > xang) {
            System.out.printf("[XeMay] Het xang! Can %.2f lit, chi con %.2f lit.%n", mucTieu, xang);
            xang = 0;
            return true;
        }
        xang -= mucTieu;
        System.out.printf("[XeMay] Da chay %.1f km, tieu thu %.2f lit. Con lai: %.2f lit.%n",
                quangDuong, mucTieu, xang);
        return false;
    }
}
