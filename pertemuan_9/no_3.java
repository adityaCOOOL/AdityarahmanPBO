package prak_p9;
import java.util.Scanner;
class Kubus {
    private double s;
    public Kubus(double s) {
        this.s = s;
    }
    public double hitungVolume() {
        return s * s * s;
    }
}
public class no_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi kubus: ");
        double sisi = input.nextDouble();

        Kubus k = new Kubus(sisi);
        System.out.println("Volume kubus = " + k.hitungVolume());
    }
}

