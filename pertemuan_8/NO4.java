package prak_p8;
import java.util.Scanner;

class Kasir{
    double harga;
    int jmlh;
    double diskon;

    Kasir(double harga){
        this.harga = harga;
        this.jmlh = 1;
        this.diskon = 0;
    }
    Kasir(double harga, int jmlh){
        this.harga = harga;
        this.jmlh = jmlh;
        this.diskon = 0;
    }
    Kasir(double harga, int jumlah, double diskon){
        this.harga = harga;
        this.jmlh = jumlah;
        this.diskon = diskon;
    }
    double hitungTot(){
        double total = harga * jmlh;
        total = total - (total * diskon / 100);
        return total;
    }
}
public class No4 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("---KASIRR---");
        System.out.println("1. Harga barang saja");
        System.out.println("2. Harga dan jumlah barang");
        System.out.println("3. Data lengkap");

        System.out.print("Pili = ");
        int pilihan = input.nextInt();

        Kasir kasir;
        if (pilihan == 1){
            System.out.print("Harga barang: ");
            double harga = input.nextDouble();
            kasir = new Kasir(harga);
        } else if (pilihan == 2){
            System.out.print("Harga barang: ");
            double harga = input.nextDouble();

            System.out.print("Jumlah barang: ");
            int jumlah = input.nextInt();
            kasir = new Kasir(harga, jumlah);
        } else if (pilihan == 3){
            System.out.print("Harga barang: ");
            double harga = input.nextDouble();

            System.out.print("Jumlah barang: ");
            int jumlah = input.nextInt();

            System.out.print("Diskon (%): ");
            double diskon = input.nextDouble();
            kasir = new Kasir(harga, jumlah, diskon);

        } else{
            System.out.println("pil gk ada!");
            return;
        }
        System.out.println("Total harga: Rp" + kasir.hitungTot());
    }
}
