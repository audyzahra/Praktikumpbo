import com.rental.model.Mobil;
import java.util.ArrayList;

public class CollectionExample {
    public static void main(String[] args) {
        // Membuat ArrayList mobil
        ArrayList<Mobil> listMobil = new ArrayList<>();

        // Tambah data ke collection
        listMobil.add(new Mobil("Mobilio", "Manual", 400000));
        listMobil.add(new Mobil("Brio", "Matic", 350000));
        listMobil.add(new Mobil("Avanza", "Matic", 500000));

        // Tampilkan semua mobil
        System.out.println("=== Daftar Mobil (ArrayList Collection) ===");
        for (Mobil m : listMobil) {
            m.tampilkanInfo();
        }

        // Contoh akses data langsung
        System.out.println("Mobil pertama di list: " + listMobil.get(0).getNama());
    }
}