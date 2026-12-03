package prak_p8;
import java.util.Scanner;
public class No2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int angka, p;
        int hasil = 1;

        System.out.print("Masukkan angka: ");
        angka = input.nextInt();
        System.out.print("Masukkan pangkat: ");
        p = input.nextInt();

        for (int i = 1; i <= p; i++) {
            hasil = hasil * angka;
        }
        System.out.println("Hasil pangkat: " + hasil);
    }
}