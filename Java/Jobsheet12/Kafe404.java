package Java.Jobsheet12;

public class Kafe404 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    static void daftarPengunjungForEach(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung (for-each):");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja + ", pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        daftarPengunjung();

        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
        daftarPengunjungForEach(tamu);

        daftarPengunjung(5, "Ali", "Budi");

        System.out.println("Total 1 argumen : " + hitungTotalBelanja(15000));
        System.out.println("Total 3 argumen : " + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("Total 5 argumen : " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}
