import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    // Data menu restoran (static agar bisa diakses MenuManajemen)
    static int jumlahMenu = 8;
    static Menu[] menu = new Menu[50];

    //Menampilkan daftar menu restoran
    public static void tampilMenu() {

        System.out.println("\n================ MENU MAKANAN ================\n");

        for (int i = 0; i < jumlahMenu; i++) {
            if (menu[i].kategori.equals("Makanan")) {
                System.out.println((i + 1) + ". " + menu[i].nama + " - Rp " + menu[i].harga);
            }
        }

        System.out.println("\n================ MENU MINUMAN ================\n");

        for (int i = 0; i < jumlahMenu; i++) {
            if (menu[i].kategori.equals("Minuman")) {
                System.out.println((i + 1) + ". " + menu[i].nama + " - Rp " + menu[i].harga);
            }
        }
        

        System.out.println();
    }

    // ====================== MENU PELANGGAN ======================

    public static void menuPelanggan() {

        tampilMenu();

        // Array untuk menyimpan pesanan pelanggan
        String[] namaPesanan = new String[100];
        int[]    jumlahPesan = new int[100];
        int[]    indeksMenu  = new int[100];
        int      totalItem   = 0;

        System.out.println("=============== PESAN ===============");
        System.out.println("(Ketik 'selesai' jika sudah selesai)\n");

        while (true) {
            System.out.print("Pesanan: ");
            String namaInput = input.nextLine().trim();

            if (namaInput.equalsIgnoreCase("selesai")) {
                if (totalItem == 0) {
                    System.out.println("Anda belum memesan apapun. Silakan pesan minimal 1 item.");
                    continue;
                }
                break;
            }

            // Cari nama menu, jika tidak ada minta input ulang
            int idxDitemukan = -1;
            for (int i = 0; i < jumlahMenu; i++) {
                if (namaInput.equalsIgnoreCase(menu[i].nama)) {
                    idxDitemukan = i;
                    break;
                }
            }

            if (idxDitemukan == -1) {
                System.out.println("Menu \"" + namaInput + "\" tidak ada dalam daftar. Silakan input ulang.");
                continue;
            }

            System.out.print("Jumlah   : ");
            int jml = 0;
            while (true) {
                try {
                    jml = Integer.parseInt(input.nextLine().trim());
                    if (jml < 1) { System.out.print("Jumlah harus lebih dari 0. Jumlah: "); }
                    else { break; }
                } catch (NumberFormatException e) {
                    System.out.print("Input tidak valid. Jumlah: ");
                }
            }

            namaPesanan[totalItem] = menu[idxDitemukan].nama;
            jumlahPesan[totalItem] = jml;
            indeksMenu[totalItem]  = idxDitemukan;
            totalItem++;
        }

        // Hitung total harga per item
        int[] hargaItem = new int[totalItem];
        int total = 0;

        for (int i = 0; i < totalItem; i++) {
            hargaItem[i] = menu[indeksMenu[i]].harga * jumlahPesan[i];
            total += hargaItem[i];
        }

        // Diskon 10% untuk total pembelian di atas Rp 100.000
        int diskon = 0;
        if (total > 100000) diskon = total * 10 / 100;

        // Promo beli 2 gratis 1 untuk semua minuman jika total > Rp 50.000
        int promoMinuman = 0;
        if (total > 50000) {
            for (int i = 0; i < totalItem; i++) {
                if (menu[indeksMenu[i]].kategori.equals("Minuman")) {
                    promoMinuman += (jumlahPesan[i] / 2) * menu[indeksMenu[i]].harga;
                }
            }
        }

        int subtotal   = total - diskon - promoMinuman;
        int pajak      = subtotal * 10 / 100;
        int layanan    = 20000;
        int totalBayar = subtotal + pajak + layanan;

        // Cetak Struk Pembayaran
        System.out.println("\n============= STRUK PEMBAYARAN =============\n");

        for (int i = 0; i < totalItem; i++) {
            System.out.println(namaPesanan[i] + " x" + jumlahPesan[i] +
                    " | Rp " + menu[indeksMenu[i]].harga + "/item" +
                    " = Rp " + hargaItem[i]);
        }

        System.out.println("\nTotal           : Rp " + total);

        if (diskon > 0)
            System.out.println("Diskon 10%      : Rp " + diskon);

        if (promoMinuman > 0)
            System.out.println("Promo Minuman   : Rp " + promoMinuman);

        if (diskon > 0 || promoMinuman > 0)
            System.out.println("Subtotal        : Rp " + subtotal);

        System.out.println("Pajak (10%)     : Rp " + pajak);
        System.out.println("Pelayanan       : Rp " + layanan);
        System.out.println("---------------------------------------------");
        System.out.println("Total Bayar     : Rp " + totalBayar);

        System.out.println("\n[Tekan Enter untuk kembali ke Menu Utama...]");
        input.nextLine();
    }

    // ====================== MENU UTAMA ======================

    public static void main(String[] args) {

        // Data awal menu restoran
        menu[0] = new Menu("Nasi Goreng", 25000, "Makanan");
        menu[1] = new Menu("Ayam Geprek", 20000, "Makanan");
        menu[2] = new Menu("Mie Ayam",    18000, "Makanan");
        menu[3] = new Menu("Nasi Padang", 30000, "Makanan");
        menu[4] = new Menu("Ice Coffee",  26000, "Minuman");
        menu[5] = new Menu("Jus Alpukat", 12000, "Minuman");
        menu[6] = new Menu("Kopi Hitam",   8000, "Minuman");
        menu[7] = new Menu("Teh Manis",    7000, "Minuman");

        while (true) {
            System.out.println("\n========================================");
            System.out.println("     APLIKASI RESTORAN SEDERHANA        ");
            System.out.println("========================================");
            System.out.println("1. Pesan Makanan (Pelanggan)");
            System.out.println("2. Kelola Menu   (Pemilik)");
            System.out.println("3. Keluar");
            System.out.println("----------------------------------------");
            System.out.print("Pilih menu: ");

            String pilihan = input.nextLine().trim();

            if (pilihan.equals("1")) {
                menuPelanggan();
            } else if (pilihan.equals("2")) {
                MenuManajemen.jalankan(menu, jumlahMenu);
                // Update jumlahMenu setelah pengelolaan (tambah/hapus)
                jumlahMenu = MenuManajemen.jumlahMenuTerkini;
            } else if (pilihan.equals("3")) {
                System.out.println("\nTerima kasih! Sampai jumpa.");
                break;
            } else {
                System.out.println("Pilihan tidak valid. Silakan input 1, 2, atau 3.");
            }
        }
    }
}