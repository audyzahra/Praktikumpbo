import com.rental.model.Mobil;
import java.util.Scanner;

public class ExceptionExample {

    // Method dengan "throws" (melempar exception ke pemanggil)
    public static int bagi(int a, int b) throws ArithmeticException {
        return a / b; // bisa lempar ArithmeticException jika b = 0
    }

    // Method dengan "throw" (secara manual melempar exception)
    public static Mobil cariMobil(Mobil[] daftar, int index) {
        if (index < 0 || index >= daftar.length) {
            throw new ArrayIndexOutOfBoundsException("Index tidak valid: " + index);
        }
        return daftar[index];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Contoh data array mobil
        Mobil[] daftarMobil = {
            new Mobil("Avanza", "Manual", 400000),
            new Mobil("Brio", "Matic", 350000)
        };

        // 1️⃣ TRY - CATCH - FINALLY
        try {
            System.out.print("Masukkan pembilang: ");
            int a = input.nextInt();
            System.out.print("Masukkan penyebut: ");
            int b = input.nextInt();

            int hasil = bagi(a, b); // method yang bisa lempar ArithmeticException
            System.out.println("Hasil pembagian = " + hasil);
        } catch (ArithmeticException e) {
            System.out.println("Error: Tidak bisa membagi dengan nol!");
        } finally {
            System.out.println("Blok finally selalu dijalankan (misal untuk menutup resource).");
        }

        System.out.println();

        // 2️⃣ THROW EXCEPTION MANUAL
        try {
            System.out.print("Masukkan index mobil yang dicari (0-1): ");
            int idx = input.nextInt();
            Mobil m = cariMobil(daftarMobil, idx);
            m.tampilkanInfo();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println();

        // 3️⃣ MULTIPLE CATCH
        try {
            System.out.print("Masukkan angka untuk parsing: ");
            String teks = input.next();
            int angka = Integer.parseInt(teks); // bisa NumberFormatException
            System.out.println("Angka hasil parsing = " + angka);
        } catch (NumberFormatException e) {
            System.out.println("Error: Input bukan angka yang valid.");
        } catch (Exception e) {
            System.out.println("Error lain: " + e.getMessage());
        }

        input.close();
    }
}