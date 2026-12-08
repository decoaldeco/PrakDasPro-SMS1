package Java.Jobsheet10;
import java.util.Arrays;

public class Numbers04 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        System.out.println("--- Kode 16: Arrays.toString per baris ---");
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }

        System.out.println("\n--- Pertanyaan 2: Arrays.toString(myNumbers) ---");
        System.out.println(Arrays.toString(myNumbers));

        System.out.println("\n--- Pertanyaan 3: Arrays.deepToString ---");
        System.out.println(Arrays.deepToString(myNumbers));

        System.out.println("\n--- Pertanyaan 5: panjang setiap baris ---");
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Panjang baris ke-" + (i + 1) + ": " + myNumbers[i].length);
        }

        System.out.println("\n--- Pertanyaan 7: myNumbers[0] = new int[7] ---");
        myNumbers[0] = new int[7];
        System.out.println(myNumbers.length);
        System.out.println(myNumbers[0].length);

        System.out.println("\n--- Diskusi: referensi vs salinan ---");
        int[][] salinan = myNumbers;
        salinan[0][0] = 99;
        System.out.println(myNumbers[0][0]);

        int[][] deepCopy = new int[myNumbers.length][];
        for (int i = 0; i < myNumbers.length; i++) {
            deepCopy[i] = Arrays.copyOf(myNumbers[i], myNumbers[i].length);
        }
        deepCopy[0][0] = 5;
        System.out.println("Asli setelah ubah deepCopy: " + myNumbers[0][0]);

        int[][] klon = myNumbers.clone();
        klon[0][0] = 7;
        System.out.println("Asli setelah ubah klon (clone): " + myNumbers[0][0]);
    }
}