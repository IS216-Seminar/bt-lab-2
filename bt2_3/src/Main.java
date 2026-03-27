import java.util.Random;
import java.util.Scanner;
import models.Carrier;
import models.Pedion;
import models.Zattacker;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        final double S = 10.0;

        System.out.print("Nhap so luong Pedion (A):    ");
        int A = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap so luong Zattacker (B): ");
        int B = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap so luong Carrier (C):   ");
        int C = Integer.parseInt(sc.nextLine().trim());

        Pedion[] pedions       = new Pedion[A];
        Zattacker[] zatters    = new Zattacker[B];
        Carrier[] carriers     = new Carrier[C];

        for (int i = 0; i < A; i++) pedions[i]  = new Pedion(rand.nextInt(5) + 1);     // F: 1-5
        for (int i = 0; i < B; i++) zatters[i]  = new Zattacker(rand.nextInt(11) + 20); // P: 20-30
        for (int i = 0; i < C; i++) carriers[i] = new Carrier(rand.nextInt(51) + 50);   // E: 50-100

        System.out.println("\nTHONG TIN DOAN ROBOT (S = " + (int) S + " km):");
        double tongNLPedion = 0, tongNLZattacker = 0, tongNLCarrier = 0;
        for (Pedion p    : pedions)  { p.hienThiThongTin(S); tongNLPedion    += p.tinhNangLuong(S); }
        for (Zattacker z : zatters)  { z.hienThiThongTin(S); tongNLZattacker += z.tinhNangLuong(S); }
        for (Carrier c   : carriers) { c.hienThiThongTin(S); tongNLCarrier   += c.tinhNangLuong(S); }

        System.out.printf("%nTong nang luong - Pedion: %.2f | Zattacker: %.2f | Carrier: %.2f%n",
                tongNLPedion, tongNLZattacker, tongNLCarrier);

        double maxNL = Math.max(tongNLPedion, Math.max(tongNLZattacker, tongNLCarrier));
        String loaiMax;
        if (maxNL == tongNLPedion)    loaiMax = "Pedion";
        else if (maxNL == tongNLZattacker) loaiMax = "Zattacker";
        else                           loaiMax = "Carrier";
        System.out.printf("Loai robot tieu thu nang luong nhieu nhat: %s (Tong: %.2f)%n", loaiMax, maxNL);

        sc.close();
    }
}
