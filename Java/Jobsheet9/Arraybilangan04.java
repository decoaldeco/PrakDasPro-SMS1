package Java.Jobsheet9;

import java.util.Arrays;

public class Arraybilangan04 {
    public static void main(String[] args) {
        // Deklarasi array berkapasitas 4 elemen
        int[] bil = new int[4];

        // Mengisi masing-masing elemen
        bil[0] = 5;
        bil[1] = 13;
        bil[2] = -7;
        bil[3] = 17;

        // Menampilkan isi array dengan for
        for (int i = 0; i < bil.length; i++) {
            System.out.println("bil[" + i + "] = " + bil[i]);
        }

        // Menampilkan isi array dengan foreach
        for (int nilai : bil) {
            System.out.println(nilai);
        }

        // Menampilkan isi array dengan Arrays.toString()
        System.out.println(Arrays.toString(bil));
    }
}