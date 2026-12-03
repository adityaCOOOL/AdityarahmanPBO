package prak_p8;
import java.util.Scanner;
public class No1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int angka;
        int hasil = 1;

        System.out.print("input angaknyA: ");
        angka = input.nextInt();

        for (int i = 1; i <= angka; i++) {
            hasil = hasil * i;
        }
        System.out.println("hasil faktorial: " + hasil);
    }
}