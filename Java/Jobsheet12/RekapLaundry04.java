package Java.Jobsheet12;

import java.util.Scanner;

public class RekapLaundry04 {

    static Scanner sc = new Scanner(System.in);

    static String[] namaLayanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static int[] hargaPerKg = {6000, 8000, 5000, 12000};
    static String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    static void inputData(int[][] data) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat cucian hari " + namaHari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data) {
        System.out.println("\n=== REKAP BERAT CUCIAN (kg) ===");
        System.out.printf("%-14s%-10s", "Layanan", "Harga/kg");
        for (String hari : namaHari) { 
            System.out.printf("%-8s", hari);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s%-10d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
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

    static void tampilLayananTertinggi(int[][] data) {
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

    static void tampilPendapatan(int[][] data) {
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        int totalSemua = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * hargaPerKg[i];
            totalSemua += pendapatan;
            System.out.printf("%-14s: Rp%,d%n", namaLayanan[i], pendapatan);
        }
        System.out.printf("%-14s: Rp%,d%n", "TOTAL", totalSemua);
    }

    public static void main(String[] args) {
        int[][] data = new int[namaLayanan.length][namaHari.length];

        inputData(data);
        tampilTabel(data);

        System.out.println("\n=== TOTAL PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println(namaLayanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTertinggi(data);

        int idxHari = hariTersibuk(data);
        System.out.println("Har`i tersibuk: " + namaHari[idxHari]);

        tampilPendapatan(data);

        sc.close();
    }
}
