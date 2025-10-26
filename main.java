import java.util.Scanner;
public class main {
    
    static Menu[] daftarMenu = {
        new Menu("Nasi Goreng", 15000, "makanan"),
        new Menu("Mie Ayam", 12000, "makanan"),
        new Menu("Ayam Bakar", 20000, "makanan"),
        new Menu("Bakso", 13000, "makanan"),
        new Menu("Jus Alpukat", 8000, "minuman"),
        new Menu("Es Teh", 5000, "minuman"),
        new Menu("Kopi", 7000, "minuman"),
        new Menu("Susu Jahe", 9000, "minuman")
    };

    static Scanner input = new Scanner(System.in);
    static double totalHarga = 0;
    static boolean pernahDapatMinumanGratis = false;

    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("        SELAMAT DATANG DI WARUNG MAKAN KAMI     ");
        System.out.println("==============================================");
        
        tampilkanMenu();
        pesanMenu();

        tampilkanStruk();
        System.out.println("\nTerima kasih telah berkunjung!");
    }
    static void tampilkanMenu() {
        System.out.println("\nDaftar Menu:");
        tampilkanItem(0);
    }
    // rekursi menampilkan menu
    static void tampilkanItem(int i) {
        if (i >= daftarMenu.length) return;
        Menu menu = daftarMenu[i];
        System.out.printf("%d. %-15s - Rp %.0f (%s)\n", i + 1, menu.getNama(), menu.getHarga(), menu.getKategori());
        tampilkanItem(i + 1);
    }
    // Proses pemesanan menu
    static void pesanMenu() {
        System.out.print("\nPilih nomor menu (1-8)");
        int pilih = input.nextInt();

        if (pilih < 1 || pilih > daftarMenu.length) {
            System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            pesanMenu();
            return;
        }

        Menu menu = daftarMenu[pilih - 1];

        System.out.print("Masukkan jumlah pesanan: ");
        int jumlah = input.nextInt();


        if (jumlah < 1) {
            System.out.println("Jumlah pesanan harus minimal 1. Silakan coba lagi.");
            pesanMenu();
            return;
        }

        double subtotal = menu.getHarga() * jumlah;
        totalHarga += subtotal;

        System.out.printf("Pesanan: %d x %s - Rp %.0f\n", jumlah, menu.getNama(), subtotal);

        System.out.print("Apakah Anda ingin memesan lagi? (y/n): ");
        String lagi = input.next();

        if (lagi.equalsIgnoreCase("y")) {
            pesanMenu();
        }
    }

    static void tampilkanStruk() {
        double pajak = totalHarga * 0.10;
        double layanan = 20000;
        double diskon = 0;
        double minumanGratis = 0;

        // Promo beli 1 gratis 1 kategori minuman jika total harga di atas 50000
        if (totalHarga > 50000) {
            Menu minumanTermurah = cariMinumanTermurah(0, null);
            if (minumanTermurah != null) {
                minumanGratis = minumanTermurah.getHarga();
                pernahDapatMinumanGratis = true;
            }
        }
        // Diskon 10% jika total harga di atas 100000
        if (totalHarga > 100000) {
            diskon = totalHarga * 0.10;
    }
        double grandTotal = totalHarga - diskon + pajak + layanan - minumanGratis;

        System.out.println("\n========== STRUK PEMBAYARAN ==========");
        System.out.printf("Total Harga      : Rp %.0f\n", totalHarga);
        System.out.printf("Pajak (10%%)    : Rp %.0f\n", pajak);
        System.out.printf("Biaya Layanan   : Rp %.0f\n", layanan);

        if (diskon > 0) {
            System.out.printf("Diskon (10%%)   : -Rp %.0f\n", diskon);
        }
        if (pernahDapatMinumanGratis) {
            System.out.printf("Minuman Gratis  : -Rp %.0f\n", minumanGratis);
        }

        System.out.printf("-------------------------------------\n");
        System.out.printf("Total Bayar\t     : Rp %.0f\n", grandTotal);
        System.out.println("=====================================");
}

    // Mencari minuman termurah secara rekursif
    static Menu cariMinumanTermurah(int index, Menu termurah) {
        if (index >= daftarMenu.length) {
            return termurah;
        }

        Menu menu = daftarMenu[index];
        if (menu.getKategori().equalsIgnoreCase("minuman")) {
            if (termurah == null || menu.getHarga() < termurah.getHarga()) {
                termurah = menu;
            }
        }
        return cariMinumanTermurah(index + 1, termurah);
    }
}

