package Java.Jobsheet12;

import java.util.Scanner;

public class HitungBalokFungsi04 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);

        System.out.println("\n--- 3 Balok ---");
        System.out.println("Balok 1 (4,3,5): LP = " + hitungLuasPermukaanBalok(4, 3, 5)
                + ", V = " + hitungVolume(5, 4, 3));
        System.out.println("Balok 2 (6,2,7): LP = " + hitungLuasPermukaanBalok(6, 2, 7)
                + ", V = " + hitungVolume(7, 6, 2));
        System.out.println("Balok 3 (10,5,3): LP = " + hitungLuasPermukaanBalok(10, 5, 3)
                + ", V = " + hitungVolume(3, 10, 5));

        input.close();
    }
}
