package prak_p9;
class Produk {
    protected String jdl;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.jdl = judul;
        this.penulis = penulis;
    }
}
class Komik extends Produk {

    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }
    public void getInfoProduk() {
        System.out.println("Judul Komik: " + jdl);
        System.out.println("Penulis: " + penulis);
    }
}
class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }
    public void getInfoProduk() {
        System.out.println("Judul Games: " + jdl);
        System.out.println("Penulis: " + penulis);
    }
}
public class no_5 {
    public static void main(String[] args) {
        Komik k = new Komik("orange", "wna");
        Games g = new Games("mlbb", "aku");

        System.out.println("Info Produk Komik:");
        k.getInfoProduk();
        System.out.println();
        System.out.println("Info Produk Game:");
        g.getInfoProduk();
    }
}