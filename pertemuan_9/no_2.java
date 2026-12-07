4package prak_p9;
import java.util.Scanner;

class Segitiga {
    protected double a;
    protected double t;
    public Segitiga(double a, double t) {
        this.a = a;
        this.t = t;
    }
}
class HitungSegitiga extends Segitiga {

    public HitungSegitiga(double a, double t) {
        super(a, t);
    }
    public double hitungLuas() {
        return 0.5 * a * t;
    }
}
public class no_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan alasnya : ");
        double alas = input.nextDouble();

        System.out.print("Masukkan tingginya : ");
        double tinggi = input.nextDouble();

        HitungSegitiga segitiga = new HitungSegitiga(alas, tinggi);
        System.out.println("Luas segitiga =  " + segitiga.hitungLuas());
    }
}
