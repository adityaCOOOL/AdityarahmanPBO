package prak_p8;
import java.util.Scanner;
public class No3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int Angka;
        String biner = "";

        System.out.print("masukkan bilangannya: ");
        Angka = input.nextInt();

        if (Angka == 0) {
            biner = "0";
        }
        while (Angka > 0) {
            int sisa = Angka % 2;
            biner = sisa + biner;
            Angka = Angka / 2;
        }
        System.out.println("Bilangan biner: " + biner);
    }
}
