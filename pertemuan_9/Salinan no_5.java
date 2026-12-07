package prak_p9;
class Produkk {
    protected String judul;
    protected String penulis;

    public Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}
class Komikk extends Produkk {
    int jumHalaman;
    public Komikk(int jumHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumHalaman = jumHalaman;
    }
    public void getInfoProdukk() {
        System.out.println("Judul Komik: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumHalaman);
    }
}
class Gamess extends Produkk {
    String waktuBermain;
    public Gamess(String waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuBermain = waktuBermain;
    }
    public void getInfoProdukk() {
        System.out.println("Judul Games: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Waktu Main: " + waktuBermain);
    }
}
public class no_6 {
    public static void main(String[] args) {
        Komikk komik = new Komikk(120, "Orange","yanto");
        Gamess games = new Gamess("4 jam","mobile legend","Moonton");

        System.out.println("Info Produk Komik:");
        komik.getInfoProdukk();

        System.out.println();
        System.out.println("Info Produk Games:");
        games.getInfoProdukk();
    }
}