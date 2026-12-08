package Java.Jobsheet10;

import java.util.Scanner;

public class Survei04 {
    public static void main(String[] args) {
        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;

        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];

        // Input jawaban (1 sampai 5) dengan validasi
        for (int i = 0; i < survei.length; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survei[i].length; j++) {
                int jawaban;
                do {
                    System.out.print("Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                    jawaban = sc.nextInt();
                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Jawaban harus antara 1 sampai 5!");
                    }
                } while (jawaban < 1 || jawaban > 5);
                survei[i][j] = jawaban;
            }
        }

        double totalKeseluruhan = 0;

        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap responden:");
        for (int i = 0; i < survei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            totalKeseluruhan += totalResponden;
            System.out.printf("Responden %d: %.2f%n", (i + 1), totalResponden / survei[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap pertanyaan:");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }
            System.out.printf("Pertanyaan %d: %.2f%n", (j + 1), totalPertanyaan / survei.length);
        }

        System.out.println("\n========================================");
        System.out.printf("Rata-rata keseluruhan: %.2f%n",
                totalKeseluruhan / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN));
    }
}