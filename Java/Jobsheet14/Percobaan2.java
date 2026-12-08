package Java.Jobsheet14;

import java.util.Scanner;

public class Percobaan2 {
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }

    static String deretPangkat(int x, int y) {
        if (y == 0) {
            return "1";
        } else {
            return x + "x" + deretPangkat(x , y - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;

        System.out.print("Bilangin yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();
        
        System.out.println(hitungPangkat(bilangan, pangkat));
        System.out.println("hitungPangkat(" + bilangan + ", " + pangkat + ") dicetak" + deretPangkat(bilangan, pangkat) + " = " + hitungPangkat(bilangan, pangkat));
    }
}
