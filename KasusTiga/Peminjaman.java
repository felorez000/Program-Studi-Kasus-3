package KasusTiga;

public class Peminjaman {
    private String namaKelompok;
    private Alat[] daftarAlat;
    private int jumlahAlat; 

    public Peminjaman(String namaKelompok) {
        this.namaKelompok = namaKelompok;
        this.daftarAlat = new Alat[10]; 
        this.jumlahAlat = 0;
    }

    public int tambahAlat(Alat alat) {
        if (jumlahAlat < 10) { 
            daftarAlat[jumlahAlat] = alat;
            jumlahAlat++;
        }
        return jumlahAlat;
    }

    public double hitungTotalTagihan() {
        double total = 0;
        for (int i = 0; i < jumlahAlat; i++) {
            total = total + daftarAlat[i].hitungBiayaSewa();
        }
        return total;
    }

    public String cekStatusPersetujuan() {
        double batas = 500000;
        if (hitungTotalTagihan() > batas) {
            return "perlu persetujuan";
        }
        return "tanpa persetujuan";
    }

    public String getNamaKelompok() {
        return namaKelompok;
    }

    public void cetakRincian() {
        System.out.println("Kelompok : " + namaKelompok);
        for (int i = 0; i < jumlahAlat; i++) {
            Alat a = daftarAlat[i];
            System.out.println(a.getNamaAlat()
                    + " | " + a.getLamaPinjam() + " hari"
                    + " | " + a.getNamaKondisi()
                    + " | Rp" + (int) a.hitungBiayaSewa());
        }
        System.out.println("Total tagihan : Rp" + (int) hitungTotalTagihan());
        System.out.println("Keterangan    : " + cekStatusPersetujuan());
        System.out.println();
    }
}