package prak_p10;

interface DataUniversitas {
    void tampilkandata();
}
class Universitas implements DataUniversitas {
    public void tampilkandata() {
        System.out.println("Data Universitas Cianjur");
        System.out.println("=============================================");
        System.out.println("Nam Universitas : Universitas Suryakancana  |");
        System.out.println("Alamat           : Pasir Gede               |");
        System.out.println("Telepon          : 08123-3210-3123          |");
        System.out.println("Provinsi         : Jawa Barat               |");
        System.out.println("Negara           : Indonesia                |");
        System.out.println("=============================================");
    }
}
public class interfacee {
    public static void main(String[] args) {
        Universitas data = new Universitas();
        data.tampilkandata();
    }
}
