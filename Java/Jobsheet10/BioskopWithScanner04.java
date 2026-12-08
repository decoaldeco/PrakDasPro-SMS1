package Java.Jobsheet10;

import java.util.Scanner;

public class BioskopWithScanner04 {
    static int bacaAngka(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            menu = bacaAngka(sc, "Pilih menu: ");

            switch (menu) {
                case 1:
                    while (true) {
                        System.out.print("Masukkan nama: ");
                        nama = sc.nextLine();

                        while (true) {
                            baris = bacaAngka(sc, "Masukkan baris: ");
                            kolom = bacaAngka(sc, "Masukkan kolom: ");

                            if (baris < 1 || baris > penonton.length) {
                                System.out.println("Baris tidak tersedia! (1-" + penonton.length + ")");
                            } else if (kolom < 1 || kolom > penonton[baris - 1].length) {
                                System.out.println("Kolom tidak tersedia! (1-" + penonton[baris - 1].length + ")");
                            } else if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1]
                                        + ", pilih kursi lain!");
                            } else {
                                break;
                            }
                        }

                        penonton[baris - 1][kolom - 1] = nama;

                        System.out.print("Input penonton lainnya? (y/n): ");
                        pilihan = sc.nextLine();
                        if (pilihan.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\nDaftar penonton:");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            // Pertanyaan 5: kursi kosong tampil ***
                            String isi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                            System.out.print(isi + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }
        } while (menu != 3);
    }
}
