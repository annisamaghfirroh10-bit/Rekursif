import java.util.Scanner;
public class Tugas1 {
    static int ganjilRekursif(int n) {
        if (n == 0) return 0;
            return (2 * n - 1) + ganjilRekursif(n - 1);
        
    }
    static int ganjilIteratif(int n) {
       int total = 0;
        for (int i = 1; i <= n; i++) {
           total += (2 * i - 1);
        }
        return total;
    }

    static int genapRekursif(int n) {
        if (n == 0) return 0;
            return (2 * n) + genapRekursif(n - 1);
        
    }
    static int genapIteratif(int n) {
       int total = 0;
        for (int i = 1; i <= n; i++) {
           total += (2 * i);
        }
        return total;
    }

    static String deretGanjil(int n) {
        String s = "";
        for (int i = 1; i <= n; i++) {
            s += (2 * i - 1) + " ";
            if (i < n) {
                s += "+ ";
            }
        }
        return s;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        int rekursif = ganjilRekursif(n);
        int iteratif = ganjilIteratif(n);

        System.out.println();
        System.out.println("Rekursif:");
        System.out.println(deretGanjil(n) + " = " +  ganjilRekursif(n));

        System.out.println();
        System.out.println("Iteratif:");
        System.out.println(deretGanjil(n) + " = " +  ganjilIteratif(n));
        
        sc.close();
    }
    
}
