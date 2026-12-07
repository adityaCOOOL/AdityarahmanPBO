package prak_p9;
class Hewannn{
    String jns;
    String cnth;

    public Hewannn(String jenis,String contoh) {
        this.jns = jenis;
        this.cnth = contoh;
    }
    public void tampilkanJenis(){
        System.out.println("- " + jns);
    }
    public void tampilkanContoh(){
        System.out.println("- " + jns + ": " + cnth);
    }
}
class Hewan2Kaki extends Hewannn{
    public Hewan2Kaki(){
        super("hewan berkki dua","kangguru, ayam, bebek, dll");
    }
}
class Hewan6Kaki extends Hewannn{
    public Hewan6Kaki() {
        super("hewan berkaki enam","capung, nyamuk, kupu-kupu, dll");
    }
}
class Hewan4Kaki extends Hewannn{
    public Hewan4Kaki() {
        super("hewan berkaki empat","kucing, anjing, kuda, dll");
    }
}
class Hewan8Kaki extends Hewannn{
    public Hewan8Kaki() {
        super("hewan berkaki delapan","kepiting, belalang, laba-laba, dll");
    }
}
public class no_1 {
    public static void main(String[] args){

        Hewan2Kaki dua = new Hewan2Kaki();
        Hewan6Kaki enam = new Hewan6Kaki();
        Hewan4Kaki empat = new Hewan4Kaki();
        Hewan8Kaki delapan = new Hewan8Kaki();

        System.out.println("Macam-macam hewan=");

        dua.tampilkanJenis();
        enam.tampilkanJenis();
        empat.tampilkanJenis();
        delapan.tampilkanJenis();

        System.out.println("Contoh hewan=");

        dua.tampilkanContoh();
        enam.tampilkanContoh();
        empat.tampilkanContoh();
        delapan.tampilkanContoh();
    }
}
