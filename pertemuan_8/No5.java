package prak_p8;
class PersegiPnjg{
    int panjang, lebar;

    PersegiPnjg(int panjang, int lebar){
        this.panjang = panjang;
        this.lebar = lebar;
    }
    int hitungLuas(){
        return panjang * lebar;
    }
}
class HitungBidang{
    int luasHitam(PersegiPnjg luar,PersegiPnjg dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }
}
public class No5{
    public static void main(String[] args) {
        PersegiPnjg  luar = new PersegiPnjg (10, 5);
        PersegiPnjg  dalam = new PersegiPnjg (8, 4);

        HitungBidang hitung = new HitungBidang();

        int hasil = hitung.luasHitam(luar, dalam);
        System.out.println("luas bidang hitam: " + hasil);
    }
}
