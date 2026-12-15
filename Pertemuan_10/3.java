package prak_p10;
//ini codingan dari tugas sebelumnya
class Produkk {
    protected String judul;
    protected String penulis;

    public Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
    public void getInfoProdukk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}
class Komikk extends Produkk {
    int jumHalaman;
    public Komikk(int halaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumHalaman = halaman;
    }

    @Override
    public void getInfoProdukk() {
        System.out.println("Judul Komik: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumHalaman);
    }
}
class Gamess extends Produkk {
    String waktuBermain;
    public Gamess(String waktu, String judul, String penulis) {
        super(judul, penulis);
        this.waktuBermain = waktu;
    }
    @Override
    public void getInfoProdukk() {
        System.out.println("Judul Games: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Waktu Main: " + waktuBermain);
    }
}
public class method_override {
    public static void main(String[] args) {

        Komikk komik = new Komikk(150, "Naruto", "Masashi Kishimoto");
        Gamess game = new Gamess("3 jam", "Minecraft", "Mojang");

        System.out.println("Info Produk Komik:");
        komik.getInfoProdukk();

        System.out.println();

        System.out.println("Info Produk Games:");
        game.getInfoProdukk();
    }
}
