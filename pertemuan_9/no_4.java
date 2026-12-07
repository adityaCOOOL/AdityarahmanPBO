package prak_p9;
class Hewann {
    protected String nama;
    public void Makan(){
        System.out.println(nama + " lagi berlari");
    }
}
class Kucing extends Hewann {
    public String display() {
        return nama;
    }
}
public class no_4 {
    public static void main(String[] args) {

        Kucing k = new Kucing();
        k.nama = "Kucing";
        k.Makan();
        System.out.println("Nama hewan: " + k.display());
    }
}