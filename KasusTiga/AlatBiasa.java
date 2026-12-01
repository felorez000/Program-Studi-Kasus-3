package KasusTiga;

public class AlatBiasa extends Alat {

    public AlatBiasa(String namaAlat, double hargaAlat, double tarifSewa,
                     int lamaPinjam, int kondisi) {
        super(namaAlat, hargaAlat, tarifSewa, lamaPinjam, kondisi);
    }

    @Override
    public double hitungBiayaSewa() {
        return super.hitungBiayaSewa() + hitungBiayaDenda();
    }
}