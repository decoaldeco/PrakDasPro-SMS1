package Java.QUIZ2;

import java.util.Scanner;

public class quiz2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan bilangan (n): ");
        int n = sc.nextInt();
        System.out.print("Masukkan pangkat (m): ");
        int m = sc.nextInt();

        int hasil = 1;
        for (int i = 1; i <= m; i++) {
            hasil *= n;
        }
        System.out.println(n + " pangkat " + m + " = " + hasil);
    }
}