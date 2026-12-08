package Java.Jobsheet9;

import java.util.Locale;
import java.util.Scanner;

public class Tugasnilai04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Memasukkan banyaknya nilai mahasiswa (harus lebih dari 0)
        int n;
        do {
            System.out.print("Masukkan banyaknya nilai mahasiswa: ");
            n = input.nextInt();
            if (n < 1) {
                System.out.println("Banyaknya nilai harus lebih dari 0.");
            }
        } while (n < 1);

        int[] nilai = new int[n];
        int total = 0;

        // Memasukkan setiap nilai satu per satu (nilai valid 0-100)
        for (int i = 0; i < nilai.length; i++) {
            do {
                System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
                nilai[i] = input.nextInt();
                if (nilai[i] < 0 || nilai[i] > 100) {
                    System.out.println("Nilai harus antara 0 sampai 100. Ulangi!");
                }
            } while (nilai[i] < 0 || nilai[i] > 100);
            total += nilai[i];
        }

        // Menghitung rata-rata
        double rata2 = (double) total / nilai.length;

        // Mencari nilai tertinggi dan terendah
        int tertinggi = nilai[0];
        int terendah = nilai[0];
        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] > tertinggi) tertinggi = nilai[i];
            if (nilai[i] < terendah) terendah = nilai[i];
        }

        // Menampilkan hasil
        System.out.println();
        System.out.println("===== HASIL PENGOLAHAN NILAI =====");
        System.out.printf(Locale.US, "Rata-rata nilai : %.2f%n", rata2);
        System.out.println("Nilai tertinggi : " + tertinggi);
        System.out.println("Nilai terendah  : " + terendah);

        System.out.println();
        System.out.println("Daftar nilai mahasiswa:");
        for (int i = 0; i < nilai.length; i++) {
            String status = (nilai[i] > 70) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilai[i] + " (" + status + ")");
        }

        input.close();
    }
}