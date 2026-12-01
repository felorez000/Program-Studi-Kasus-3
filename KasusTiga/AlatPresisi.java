package KasusTiga;

public class AlatPresisi extends Alat {
    private double biayaKalibrasi;

    public AlatPresisi(String namaAlat, double hargaAlat, double tarifSewa,
                       int lamaPinjam, int kondisi) {
        super(namaAlat, hargaAlat, tarifSewa, lamaPinjam, kondisi);
        this.biayaKalibrasi = 20000; 
    }

    public double getBiayaKalibrasi() {
        return biayaKalibrasi;
    }

    @Override
    public double hitungBiayaSewa() {
        return super.hitungBiayaSewa() + hitungBiayaDenda() + getBiayaKalibrasi();
    }
}