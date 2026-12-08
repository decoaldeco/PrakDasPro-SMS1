package Java.Jobsheet12;
import java.util.Scanner;
public class RekapLaundryDinamis04 {
    static Scanner sc = new Scanner(System.in);

    static void inputLayanan(String[] namaLayanan, int[] hargaPerKg) {
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + " : ");
            namaLayanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + namaLayanan[i] + " : ");
            hargaPerKg[i] = Integer.parseInt(sc.nextLine());
        }
    }

    static void inputData(int[][] data, String[] namaLayanan) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat cucian Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = Integer.parseInt(sc.nextLine());
            }
        }
    }

    static void tampilTabel(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        System.out.printf("%-16s%-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-10s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-16s%-10d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] namaLayanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan cucian terbanyak: " + namaLayanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = -1;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        long totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * hargaPerKg[i];
            totalSemua += pendapatan;
            System.out.printf("%-16s: Rp%,d%n", namaLayanan[i], pendapatan);
        }
        System.out.printf("%-16s: Rp%,d%n", "TOTAL", totalSemua);
    }

    public static void main(String[] args) {
        System.out.print("Jumlah layanan : ");
        int jumlahLayanan = Integer.parseInt(sc.nextLine());
        System.out.print("Jumlah hari    : ");
        int jumlahHari = Integer.parseInt(sc.nextLine());

        String[] namaLayanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayanan(namaLayanan, hargaPerKg);
        inputData(data, namaLayanan);

        tampilTabel(data, namaLayanan, hargaPerKg);

        System.out.println("\n=== TOTAL PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println(namaLayanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTertinggi(data, namaLayanan);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxHari + 1));

        tampilPendapatan(data, namaLayanan, hargaPerKg);

        sc.close();
    }
}
