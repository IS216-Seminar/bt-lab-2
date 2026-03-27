import java.util.Scanner;
import models.HinhChuNhat;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu dai: ");
        double dai = sc.nextDouble();
        System.out.print("Nhap chieu rong: ");
        double rong = sc.nextDouble();

        HinhChuNhat hcn = new HinhChuNhat(dai, rong);
        System.out.println(hcn);
        sc.close();
    }
}
