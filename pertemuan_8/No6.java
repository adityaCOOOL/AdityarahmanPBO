package prak_p8;
class hasil{
    double Ratarata;
    hasil(double Ratarata) {
        this.Ratarata = Ratarata;
    }
}
class nilai {
    double nl1, nl2, nl3;

    nilai(double n1, double n2, double n3) {
        this.nl1 = n1;
        this.nl2 = n2;
        this.nl3 = n3;
    }
    hasil hitungRataRata() {
        double rata = (nl1 + nl2 + nl3)/3;

        return new hasil(rata);
    }
}
public class No6 {
    public static void main(String[] args) {

        nilai data = new nilai(50, 70, 90);

        hasil hasil = data.hitungRataRata();
        System.out.println("Rata-rata: " + hasil.Ratarata);
    }
}
