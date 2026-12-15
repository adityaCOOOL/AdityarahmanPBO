package prak_p10;
class Kendaraan {
    public String model;
    public void informasi() {
        System.out.println("Model: " + model);
    }
}
class Mobil extends Kendaraan {
    public String Nama;
    public String Jenis;
    @Override
    public void informasi() {
        System.out.println("Info mobil");
        System.out.println("Model: " + model);
        System.out.println("Nama: " + Nama);
        System.out.println("Jenis: " + Jenis);
    }
}
class Pesawat extends Kendaraan {
    public String Nama;
    public String Jenis;
    @Override
    public void informasi() {
        System.out.println("Info Pesawat");
        System.out.println("Model: " + model);
        System.out.println("Nama: " + Nama);
        System.out.println("Jenis: " + Jenis);
    }
}
class KapalLaut extends Kendaraan {
    public String Nama;
    public String Jenis;
    @Override
    public void informasi() {
        System.out.println("Info Kapal Laut");
        System.out.println("Model: " + model);
        System.out.println("Nama: " + Nama);
        System.out.println("Jenis: " + Jenis);
    }
}
public class noo7 {
    public static void main(String[] args) {

        Mobil mobil1 = new Mobil();
        mobil1.model = "fronxx";
        mobil1.Nama = "Suzuki";
        mobil1.Jenis = "City Car";
        mobil1.informasi();

        System.out.println();
        Pesawat pesawat1 = new Pesawat();
        pesawat1.model = "2312";
        pesawat1.Nama = "boeing";
        pesawat1.Jenis = "Pesawat";
        pesawat1.informasi();
        System.out.println();

        KapalLaut kapal1 = new KapalLaut();
        kapal1.model = "kapal laud";
        kapal1.Nama = "capal";
        kapal1.Jenis = "Kapal di air";
        kapal1.informasi();
    }
}