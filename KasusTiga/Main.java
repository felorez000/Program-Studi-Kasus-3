package KasusTiga;

public class Main {
    public static void main(String[] args) {
        Peminjaman timX = new Peminjaman("Tim X");
        timX.tambahAlat(new AlatBiasa("Multimeter", 300000, 5000, 4, 1));
        timX.tambahAlat(new AlatPresisi("Osiloskop", 3000000, 15000, 2, 2));

        Peminjaman timY = new Peminjaman("Tim Y");
        timY.tambahAlat(new AlatBiasa("Solder set", 150000, 3000, 3, 3));
        timY.tambahAlat(new AlatBiasa("Multimeter", 300000, 5000, 1, 1));

        Peminjaman timZ = new Peminjaman("Tim Z");
        timZ.tambahAlat(new AlatPresisi("Osiloskop", 3000000, 15000, 1, 1));

        Peminjaman tim1 = new Peminjaman("Tim 1 (data batas)");
        tim1.tambahAlat(new AlatBiasa("Multimeter", 300000, 5000, 3, 3));
        tim1.tambahAlat(new AlatBiasa("Solder set", 150000, 3000, 5, 3));
        tim1.tambahAlat(new AlatBiasa("Multimeter", 300000, 5000, 4, 1));

        Peminjaman tim2 = new Peminjaman("Tim 2 (data tambahan)");
        tim2.tambahAlat(new AlatBiasa("Solder set", 150000, 3000, 2, 2));
        tim2.tambahAlat(new AlatPresisi("Osiloskop", 3000000, 15000, 1, 3));

        Peminjaman[] semua = new Peminjaman[5];
        semua[0] = timX;
        semua[1] = timY;
        semua[2] = timZ;
        semua[3] = tim1;
        semua[4] = tim2;

        for (Peminjaman p : semua) {
            p.cetakRincian();
        }
    }
}