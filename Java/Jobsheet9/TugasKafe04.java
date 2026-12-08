package Java.Jobsheet9;

import java.util.Locale;
import java.util.Scanner;

public class TugasKafe04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Locale idr = Locale.forLanguageTag("id-ID"); // format angka: 15.000

        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng",
                         "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        // Menampilkan daftar menu
        System.out.println("========== KAFE KAMPUS ==========");
        System.out.println("Daftar Menu:");
        for (int i = 0; i < menu.length; i++) {
            System.out.printf(idr, "%2d. %-16s Rp %,d%n", i + 1, menu[i], harga[i]);
        }

        // ---------- Fitur 1: pencarian menu (linear search) ----------
        System.out.println();
        System.out.println("--- Cari Menu ---");
        String cari;
        do {
            System.out.print("Masukkan nama menu yang dicari (ketik 'selesai' untuk lanjut): ");
            cari = input.nextLine().trim();

            if (!cari.equalsIgnoreCase("selesai")) {
                int indeks = -1;
                for (int i = 0; i < menu.length; i++) {
                    if (menu[i].equalsIgnoreCase(cari)) {
                        indeks = i;
                        break;
                    }
                }
                if (indeks != -1) {
                    System.out.printf(idr, "%s tersedia, harga Rp %,d%n", menu[indeks], harga[indeks]);
                } else {
                    System.out.println("Maaf, menu \"" + cari + "\" tidak tersedia.");
                }
            }
        } while (!cari.equalsIgnoreCase("selesai"));

        // ---------- Fitur 2: pemesanan ----------
        System.out.println();
        System.out.println("--- Pemesanan ---");
        int jumlah;
        do {
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            String teks = input.nextLine().trim();
            if (teks.matches("\\d{1,2}")) {
                jumlah = Integer.parseInt(teks);
            } else {
                jumlah = 0;
            }
            if (jumlah < 1) {
                System.out.println("Jumlah item harus bilangan bulat 1 sampai 99.");
            }
        } while (jumlah < 1);

        String[] pesanan = new String[jumlah];   // array pesanan (terpisah dari array menu)
        int[] hargaPesanan = new int[jumlah];
        int total = 0;

        for (int i = 0; i < jumlah; i++) {
            int indeks = -1;
            do {
                System.out.print("Pesanan ke-" + (i + 1) + " (nama menu): ");
                String nama = input.nextLine().trim();

                // linear search + validasi nama menu
                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(nama)) {
                        indeks = j;
                        break;
                    }
                }
                if (indeks == -1) {
                    System.out.println("Menu tidak tersedia. Pilih menu sesuai daftar!");
                }
            } while (indeks == -1);

            pesanan[i] = menu[indeks];
            hargaPesanan[i] = harga[indeks];
            total += harga[indeks];
        }

        // ---------- Menampilkan daftar pesanan dan total biaya ----------
        System.out.println();
        System.out.println("========== DAFTAR PESANAN ==========");
        System.out.printf("%-4s%-20s%12s%n", "No", "Menu", "Harga");
        System.out.println("------------------------------------");
        for (int i = 0; i < jumlah; i++) {
            System.out.printf("%-4d%-20s%12s%n", i + 1, pesanan[i],
                    String.format(idr, "Rp %,d", hargaPesanan[i]));
        }
        System.out.println("------------------------------------");
        System.out.printf("%-24s%12s%n", "TOTAL BIAYA", String.format(idr, "Rp %,d", total));

        input.close();
    }
}