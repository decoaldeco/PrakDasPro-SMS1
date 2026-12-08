package Java.JobsheetLatihan;
import java.util.Scanner;

public class Pegawai04 {

    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                int jam;
                do {
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jam = sc.nextInt();
                    if (jam < 0 || jam > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jam < 0 || jam > 12);
                jamKerja[i][j] = jam;
            }
            sc.nextLine();
        }

        System.out.println("\n=== REKAP PER PEGAWAI ===");
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            int totalPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalPegawai += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }

            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalPegawai);

            System.out.println("Nama                : " + nama[i]);
            System.out.println("Total jam kerja     : " + totalPegawai);
            System.out.println("Jam terbanyak/hari  : " + terbanyak);
            System.out.println("Status              : " + status);
            System.out.println();
        }

        System.out.println("=== TOTAL JAM KERJA PER HARI ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total tertinggi: hari " + (hariTertinggi + 1)
                + " (" + totalPerHari[hariTertinggi] + " jam)");

        sc.close();
    }
}