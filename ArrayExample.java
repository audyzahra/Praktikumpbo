import com.rental.model.Mobil;

public class ArrayExample {
    public static void main(String[] args) {
        // Membuat array mobil
        Mobil[] daftarMobil = new Mobil[3];

        // Isi data
        daftarMobil[0] = new Mobil("Avanza", "Manual", 400000);
        daftarMobil[1] = new Mobil("Brio", "Matic", 350000);
        daftarMobil[2] = new Mobil("Hiace", "Minibus", 1200000);

        // Tampilkan semua mobil dalam array
        System.out.println("=== Daftar Mobil (Array) ===");
        for (int i = 0; i < daftarMobil.length; i++) {
            daftarMobil[i].tampilkanInfo();
        }
    }
}