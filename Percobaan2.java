import java.util.Scanner;

public class Percobaan2 {
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return 1;
        } else {
            return x * hitungPangkat(x, y - 1);
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil *= x;
        }
        return hasil;
    }

    static String deretPangkat(int x, int y) {
        if (y == 0) return "1";
        String s = "";
            for (int i = 0; i < y; i++) {
                s += x + "x";
            }
            return s + "1";
        }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("bilangan yang dihitung: ");
        int bilangan = sc.nextInt();

        System.out.print("Pangkat: ");
        int pangkat = sc.nextInt();

        int rekursif = hitungPangkat(bilangan, pangkat);
        int iteratif = hitungPangkatIteratif(bilangan, pangkat);

        if (rekursif == iteratif) {
            System.out.println("Hasil kedua fungsi sama");
        } else {
            System.out.println("Hasil kedua fungsi berbeda");
        }
        sc.close();
    }
}
