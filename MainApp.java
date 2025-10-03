import com.rental.model.Mobil;

public class MainApp {
    public static void main(String[] args) {
        // Membuat objek mobil dari package model
        Mobil mobil1 = new Mobil("Avanza", "Manual", 400000);
        Mobil mobil2 = new Mobil("Brio", "Matic", 350000);

        // Menampilkan data mobil
        mobil1.tampilkanInfo();
        mobil2.tampilkanInfo();
    }
}