import models.XeMay;
import models.XeTai;

public class Main {
    public static void main(String[] args) {
        // --- Test XeMay ---
        System.out.println("=== XE MAY ===");
        XeMay xeMay = new XeMay();
        xeMay.doXang(5);        // Do 5 lit xang
        xeMay.themHang(50);     // Them 50 kg hang
        System.out.printf("Xang: %.2f lit | Hang: %.2f kg%n", xeMay.luongXangCon(), xeMay.getHang());
        xeMay.chay(100);
        xeMay.chay(100);
        System.out.println("Het xang? " + xeMay.hetXang());
        xeMay.botHang(20);
        System.out.printf("Sau khi bot 20kg hang, Hang con: %.2f kg%n", xeMay.getHang());

        // --- Test XeTai ---
        System.out.println("\n=== XE TAI ===");
        XeTai xeTai = new XeTai();
        xeTai.doXang(50);       // Do 50 lit xang
        xeTai.themHang(500);    // Them 500 kg hang
        System.out.printf("Xang: %.2f lit | Hang: %.2f kg%n", xeTai.luongXangCon(), xeTai.getHang());
        xeTai.chay(100);
        System.out.printf("Luong xang con: %.2f lit%n", xeTai.luongXangCon());
        System.out.println("Het xang? " + xeTai.hetXang());
    }
}
