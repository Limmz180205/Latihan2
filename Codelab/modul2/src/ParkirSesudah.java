
public class ParkirSesudah {
    public static void main(String[] args) {
        Parkir kendaraan = new Parkir("N1234CD", 8, 12);
        kendaraan.tampilkanInfo();
    }
}

class Parkir {
    private final String platNomor;
    private final int jamMasuk;
    private final int jamKeluar;

    // Konstruktor
    public Parkir(String platNomor, int jamMasuk, int jamKeluar) {
        this.platNomor = platNomor;
        this.jamMasuk = jamMasuk;
        this.jamKeluar = jamKeluar;
    }

    // Hitung lama parkir
    public int hitungLamaParkir() {
        return jamKeluar - jamMasuk;
    }

    // Hitung biaya parkir
    public int hitungBiayaParkir() {
        int lama = hitungLamaParkir();
        if (lama <= 2) {
            return lama * 2000;
        } else {
            return 4000 + (lama - 2) * 1000;
        }
    }

    /**
     *
     */
    // Tampilkan informasi
    public void tampilkanInfo() {
        System.out.println("Plat Nomor : " + platNomor);
        System.out.println("Lama Parkir: " + hitungLamaParkir() + " jam");
        System.out.println("Biaya Parkir: Rp" + hitungBiayaParkir());
    }
}
