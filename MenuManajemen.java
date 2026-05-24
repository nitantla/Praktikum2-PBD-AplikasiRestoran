import java.util.Scanner;

public class MenuManajemen {

    static Scanner input = new Scanner(System.in);
    static int jumlahMenuTerkini = 0; // disimpan di sini agar bisa dibaca Main

    // ====================== MENU PENGELOLAAN ======================

    public static void jalankan(Menu[] daftarMenu, int jumlahMenu) {
        jumlahMenuTerkini = jumlahMenu;

        while (true) {
            System.out.println("\n========================================");
            System.out.println("        KELOLA MENU RESTORAN            ");
            System.out.println("========================================");
            System.out.println("1. Lihat Daftar Menu");
            System.out.println("2. Tambah Menu Baru");
            System.out.println("3. Ubah Harga Menu");
            System.out.println("4. Hapus Menu");
            System.out.println("5. Kembali ke Menu Utama");
            System.out.println("----------------------------------------");
            System.out.print("Pilih menu: ");

            String pilihan = input.nextLine().trim();

            if (pilihan.equals("1")) {
                tampilMenuNomor(daftarMenu);
                System.out.println("\n[Tekan Enter untuk kembali...]");
                input.nextLine();
            } else if (pilihan.equals("2")) {
                tambahMenu(daftarMenu);
            } else if (pilihan.equals("3")) {
                ubahHarga(daftarMenu);
            } else if (pilihan.equals("4")) {
                hapusMenu(daftarMenu);
            } else if (pilihan.equals("5")) {
                System.out.println("Kembali ke Menu Utama...");
                break;
            } else {
                System.out.println("Pilihan tidak valid. Silakan input 1 sampai 5.");
            }
        }
    }

    // ====================== LIHAT MENU (BERNOMOR) ======================

    public static void tampilMenuNomor(Menu[] daftarMenu) {
        System.out.println("\n================ DAFTAR MENU ================\n");

        if (jumlahMenuTerkini == 0) {
            System.out.println("(Belum ada menu tersedia)");
            return;
        }

        System.out.println("No  | Kategori | Nama Menu            | Harga");
        System.out.println("----+----------+----------------------+-----------");
        for (int i = 0; i < jumlahMenuTerkini; i++) {
            System.out.printf("%-3d | %-8s | %-20s | Rp %d%n",
                    (i + 1), daftarMenu[i].kategori, daftarMenu[i].nama, daftarMenu[i].harga);
        }
        System.out.println();
    }

    // ====================== TAMBAH MENU ======================

    public static void tambahMenu(Menu[] daftarMenu) {
        System.out.println("\n================ TAMBAH MENU BARU ================\n");

        if (jumlahMenuTerkini >= daftarMenu.length) {
            System.out.println("Kapasitas menu penuh! Tidak dapat menambah menu baru.");
            return;
        }

        System.out.print("Berapa banyak menu yang ingin ditambahkan? : ");
        int banyakTambah = 0;
        while (true) {
            try {
                banyakTambah = Integer.parseInt(input.nextLine().trim());
                if (banyakTambah < 1) {
                    System.out.print("Jumlah harus lebih dari 0. Masukkan lagi: ");
                } else if (banyakTambah > (daftarMenu.length - jumlahMenuTerkini)) {
                    System.out.print("Kapasitas hanya tersisa " + (daftarMenu.length - jumlahMenuTerkini) + " slot. Masukkan lagi: ");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.print("Input tidak valid. Masukkan angka: ");
            }
        }

        for (int k = 0; k < banyakTambah; k++) {
            System.out.println("\n--- Menu ke-" + (k + 1) + " ---");

            System.out.print("Nama menu   : ");
            String nama = input.nextLine().trim();

            System.out.print("Harga       : Rp ");
            int harga = 0;
            while (true) {
                try {
                    harga = Integer.parseInt(input.nextLine().trim());
                    if (harga < 0) { System.out.print("Harga tidak boleh negatif. Harga: Rp "); }
                    else { break; }
                } catch (NumberFormatException e) {
                    System.out.print("Input tidak valid. Harga: Rp ");
                }
            }

            String kategori = "";
            while (true) {
                System.out.print("Kategori (Makanan/Minuman): ");
                kategori = input.nextLine().trim();
                if (kategori.equalsIgnoreCase("Makanan") || kategori.equalsIgnoreCase("Minuman")) {
                    kategori = kategori.substring(0, 1).toUpperCase() + kategori.substring(1).toLowerCase();
                    break;
                } else {
                    System.out.println("Kategori tidak valid. Pilih 'Makanan' atau 'Minuman'.");
                }
            }

            System.out.println("\nKonfirmasi tambah menu:");
            System.out.println("  Nama     : " + nama);
            System.out.println("  Harga    : Rp " + harga);
            System.out.println("  Kategori : " + kategori);
            System.out.print("Apakah Anda yakin? (Ya/Tidak): ");

            while (true) {
                String konfirmasi = input.nextLine().trim();
                if (konfirmasi.equalsIgnoreCase("Ya")) {
                    daftarMenu[jumlahMenuTerkini] = new Menu(nama, harga, kategori);
                    jumlahMenuTerkini++;
                    System.out.println("Menu \"" + nama + "\" berhasil ditambahkan!");
                    break;
                } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
                    System.out.println("Penambahan menu ke-" + (k + 1) + " dibatalkan.");
                    break;
                } else {
                    System.out.print("Input tidak valid. Ketik 'Ya' atau 'Tidak': ");
                }
            }
        }
    }

    // ====================== UBAH HARGA ======================

    public static void ubahHarga(Menu[] daftarMenu) {
        System.out.println("\n================ UBAH HARGA MENU ================\n");
        tampilMenuNomor(daftarMenu);

        if (jumlahMenuTerkini == 0) {
            System.out.println("Tidak ada menu yang tersedia.");
            return;
        }

        System.out.print("Masukkan nomor menu yang ingin diubah harganya: ");
        int nomor = pilihNomorMenu();
        Menu menuDipilih = daftarMenu[nomor - 1];

        System.out.println("\nMenu dipilih   : " + menuDipilih.nama);
        System.out.println("Harga saat ini : Rp " + menuDipilih.harga);
        System.out.print("Harga baru     : Rp ");

        int hargaBaru = 0;
        while (true) {
            try {
                hargaBaru = Integer.parseInt(input.nextLine().trim());
                if (hargaBaru < 0) { System.out.print("Harga tidak boleh negatif. Harga baru: Rp "); }
                else { break; }
            } catch (NumberFormatException e) {
                System.out.print("Input tidak valid. Harga baru: Rp ");
            }
        }

        System.out.println("\nKonfirmasi ubah harga:");
        System.out.println("  Menu        : " + menuDipilih.nama);
        System.out.println("  Harga lama  : Rp " + menuDipilih.harga);
        System.out.println("  Harga baru  : Rp " + hargaBaru);
        System.out.print("Apakah Anda yakin? (Ya/Tidak): ");

        while (true) {
            String konfirmasi = input.nextLine().trim();
            if (konfirmasi.equalsIgnoreCase("Ya")) {
                menuDipilih.harga = hargaBaru;
                System.out.println("Harga \"" + menuDipilih.nama + "\" berhasil diubah menjadi Rp " + hargaBaru + "!");
                break;
            } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
                System.out.println("Perubahan harga dibatalkan.");
                break;
            } else {
                System.out.print("Input tidak valid. Ketik 'Ya' atau 'Tidak': ");
            }
        }
    }

    // ====================== HAPUS MENU ======================

    public static void hapusMenu(Menu[] daftarMenu) {
        System.out.println("\n================ HAPUS MENU ================\n");
        tampilMenuNomor(daftarMenu);

        if (jumlahMenuTerkini == 0) {
            System.out.println("Tidak ada menu yang tersedia.");
            return;
        }

        System.out.print("Masukkan nomor menu yang ingin dihapus: ");
        int nomor = pilihNomorMenu();
        Menu menuDipilih = daftarMenu[nomor - 1];

        System.out.println("\nKonfirmasi hapus menu:");
        System.out.println("  Nama     : " + menuDipilih.nama);
        System.out.println("  Harga    : Rp " + menuDipilih.harga);
        System.out.println("  Kategori : " + menuDipilih.kategori);
        System.out.print("Apakah Anda yakin ingin menghapus menu ini? (Ya/Tidak): ");

        while (true) {
            String konfirmasi = input.nextLine().trim();
            if (konfirmasi.equalsIgnoreCase("Ya")) {
                String namaHapus = menuDipilih.nama;
                // Geser elemen array ke kiri
                for (int i = nomor - 1; i < jumlahMenuTerkini - 1; i++) {
                    daftarMenu[i] = daftarMenu[i + 1];
                }
                daftarMenu[jumlahMenuTerkini - 1] = null;
                jumlahMenuTerkini--;
                System.out.println("Menu \"" + namaHapus + "\" berhasil dihapus!");
                break;
            } else if (konfirmasi.equalsIgnoreCase("Tidak")) {
                System.out.println("Penghapusan menu dibatalkan.");
                break;
            } else {
                System.out.print("Input tidak valid. Ketik 'Ya' atau 'Tidak': ");
            }
        }
    }

    // ====================== HELPER ======================

    public static int pilihNomorMenu() {
        while (true) {
            try {
                int nomor = Integer.parseInt(input.nextLine().trim());
                if (nomor >= 1 && nomor <= jumlahMenuTerkini) {
                    return nomor;
                } else {
                    System.out.print("Nomor tidak valid. Masukkan antara 1 - " + jumlahMenuTerkini + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Input tidak valid. Masukkan nomor menu: ");
            }
        }
    }
}