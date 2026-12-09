import java.util.Scanner;
public class no2Percobaan3 {

    // Rekursif
    static double hargaAkhirRekursif(double harga, int tahap) {
        if (tahap == 0) {
            return harga;
        }
        return 0.9 * hargaAkhirRekursif(harga, tahap - 1);
    }

    // Iteratif
    static double hargaAkhirIteratif(double harga, int tahap) {
        double hasil = harga;
        for (int i = 1; i <= tahap; i++) {
            hasil = hasil * 0.9;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Harga awal: ");
        double harga = sc.nextDouble();
        System.out.print("Jumlah tahap diskon: ");
        int tahap = sc.nextInt();

        System.out.println("Rekursif: " + hargaAkhirRekursif(harga, tahap));
        System.out.println("Iteratif: " + hargaAkhirIteratif(harga, tahap));

        sc.close();
    }
}
