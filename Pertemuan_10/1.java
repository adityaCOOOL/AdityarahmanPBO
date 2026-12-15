package prak_p10;

class Bentuk {
    public double luas(){
        return 0;
    }
}
class PersegiPanjang extends Bentuk{
    double p = 33;
    double l = 8;
    @Override
    public double luas(){
        return p * l;
    }
}
class BujurSangkar extends Bentuk{
    double s = 10;
    @Override
    public double luas(){
        return s * s;
    }
}
class Segitiga extends Bentuk{
    double a = 9;
    double t = 4    ;
    @Override
    public double luas() {
        return 0.5 * a * t;
    }
}
class Lingkaran extends Bentuk{
    double j = 11;
    @Override
    public double luas(){
        return 3.14 * j * j;
    }
}
public class polimerpismee{
    public static void main(String[] args){
        Bentuk b1 = new PersegiPanjang();
        Bentuk b2 = new BujurSangkar();
        Bentuk b3 = new Segitiga();
        Bentuk b4 = new Lingkaran();

        System.out.println("luas Persegi Panjang = " + b1.luas());
        System.out.println("luas Bujur Sangkar = " + b2.luas());
        System.out.println("luas Segitiga =  " + b3.luas());
        System.out.println("luas Lingkaran = " + b4.luas());
    }
}