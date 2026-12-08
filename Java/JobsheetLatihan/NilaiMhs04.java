package Java.JobsheetLatihan;
import java.util.Scanner;

public class NilaiMhs04 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }

    public static double bacaNilai(Scanner sc, String label) {
        double nilai;
        do {
            System.out.print(label + ": ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid (0-100), ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.print("\nNama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = bacaNilai(sc, "Nilai Kuis");
            double uts = bacaNilai(sc, "Nilai UTS");
            double uas = bacaNilai(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += bacaNilai(sc, "Nilai Tugas " + i);
            }
            double rataTugas = totalTugas / 5;

            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.println("Nilai Akhir: " + nilaiAkhir);
            System.out.println("Status     : " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.next();
            sc.nextLine();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP ===");
        System.out.println("Jumlah mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah lulus     : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}