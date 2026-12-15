package prak_p10;

class Produkk {
    protected String judul;
    protected String penulis;

    public Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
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
        System.out.println("Judul Komik: " + getJudul());
        System.out.println("Penulis: " + getPenulis());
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
        System.out.println("Judul Games: " + getJudul());
        System.out.println("Penulis: " + getPenulis());
        System.out.println("Waktu Main: " + waktuBermain);
    }
}
public class sttee_getter {
    public static void main(String[] args) {

        Komikk komik = new Komikk(150, "One Piece", "Eiichiro Oda");
        Gamess game = new Gamess("3 jam", "Minecraft", "Mojang");

        komik.setJudul("Naruto");
        komik.setPenulis("Masashi Kishimoto");

        System.out.println("Info Produk Komik:");
        komik.getInfoProdukk();

        System.out.println();

        System.out.println("Info Produk Games:");
        game.getInfoProdukk();
    }
}
