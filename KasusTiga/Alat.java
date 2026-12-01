package KasusTiga;

public class Alat {
    private String namaAlat;
    private double hargaAlat;
    private double tarifSewa;
    private int lamaPinjam;
    private int kondisi; // 1 = baik, 2 = rusak ringan, 3 = rusak berat

    public Alat(String namaAlat, double hargaAlat, double tarifSewa,
                int lamaPinjam, int kondisi) {
        this.namaAlat = namaAlat;
        this.hargaAlat = hargaAlat;
        this.tarifSewa = tarifSewa;
        this.lamaPinjam = lamaPinjam;
        this.kondisi = kondisi;
    }

    public double hitungBiayaSewa() {
        return tarifSewa * lamaPinjam;
    }

    public double hitungBiayaDenda() {
        if (kondisi == 2) {
            return 0.25 * hargaAlat; 
        } else if (kondisi == 3) {
            return hargaAlat; 
        }
        return 0;
    }

    public String getNamaAlat() {
        return namaAlat;
    }

    public int getLamaPinjam() {
        return lamaPinjam;
    }

    public String getNamaKondisi() {
        if (kondisi == 2) {
            return "rusak ringan";
        } else if (kondisi == 3) {
            return "rusak berat";
        }
        return "baik";
    }

}