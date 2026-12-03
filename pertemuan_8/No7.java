package prak_p8;
class Barisan{
    void tampilkan(int[] Angka) {

        Angka[0] = 6;
        Angka[1] = 12;
        Angka[2] = 24;
        Angka[3] = 48;
        Angka[4] = 96;
        System.out.println("barisan angka:");
        for (int i = 0; i < Angka.length; i++) {
            System.out.print(Angka[i] + " ");
        }
    }
}
public class No7 {
    public static void main(String[] args) {
        int[] Data = new int[5];
        Barisan B = new Barisan();

        B.tampilkan(Data);
    }
}
