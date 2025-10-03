import com.rental.model.Mobil;
import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {
        // Membuat HashMap dengan key = String (id mobil), value = Mobil
        HashMap<String, Mobil> mapMobil = new HashMap<>();

        // Tambah data mobil ke HashMap
        mapMobil.put("M01", new Mobil("Avanza", "Manual", 400000));
        mapMobil.put("M02", new Mobil("Brio", "Matic", 350000));
        mapMobil.put("M03", new Mobil("Hiace", "Minibus", 1200000));

        // Tampilkan semua data dalam HashMap
        System.out.println("=== Daftar Mobil (HashMap) ===");
        for (String key : mapMobil.keySet()) {
            System.out.println("ID: " + key);
            mapMobil.get(key).tampilkanInfo();
        }

        // Contoh: ambil mobil berdasarkan ID
        String cariID = "M02";
        System.out.println("=== Cari Mobil dengan ID: " + cariID + " ===");
        Mobil hasil = mapMobil.get(cariID);
        if (hasil != null) {
            hasil.tampilkanInfo();
        } else {
            System.out.println("Mobil dengan ID " + cariID + " tidak ditemukan.");
        }
    }
}