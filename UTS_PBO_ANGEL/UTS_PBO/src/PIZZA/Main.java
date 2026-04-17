package PIZZA;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Pizza> daftarPizza = new ArrayList<>();
    static ArrayList<Pesanan> daftarPesanan = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {
            System.out.println("\n=== SISTEM PEMESANAN PIZZA ONLINE ===");
            System.out.println("1. Tambah Menu Pizza");
            System.out.println("2. Lihat Menu Pizza");
            System.out.println("3. Update Menu Pizza");
            System.out.println("4. Hapus Menu Pizza");
            System.out.println("5. Tambah Pesanan");
            System.out.println("6. Lihat Pesanan");
            System.out.println("7. Exit");

            System.out.print("Pilih Menu: ");
            pilihan = input.nextInt();
            input.nextLine();  // clear buffer

            switch (pilihan) {
                case 1:
                    tambahPizza();
                    break;
                case 2:
                    lihatPizza();
                    break;
                case 3:
                    updatePizza();
                    break;
                case 4:
                    hapusPizza();
                    break;
                case 5:
                    tambahPesanan();
                    break;
                case 6:
                    lihatPesanan();
                    break;
                case 7:
                    System.out.println("Terima kasih telah menggunakan sistem pemesanan pizza!");
                    break;
                default:
                    System.out.println("Pilihan menu tidak tersedia! Silakan coba lagi.");
            }
        } while (pilihan != 7);
    }

    // ==================== MENU PIZZA ====================

    static void tambahPizza() {
        System.out.println("\n--- Tambah Menu Pizza ---");
        System.out.print("Nama Pizza     : ");
        String nama = input.nextLine();

        System.out.print("Ukuran Pizza   : ");
        String ukuran = input.nextLine();

        System.out.print("Harga Dasar    : ");
        int harga = input.nextInt();
        input.nextLine();

        // Percabangan dengan if-else + switch-case
        System.out.println("Jenis Pizza:");
        System.out.println("1. Pizza Biasa");
        System.out.println("2. Pizza Spesial (ada diskon)");
        System.out.print("Pilih jenis (1/2): ");
        int jenis = input.nextInt();
        input.nextLine();

        Pizza pizzaBaru;

        if (jenis == 1) {
            pizzaBaru = new PizzaBiasa(nama, ukuran, harga);
        } else if (jenis == 2) {
            System.out.print("Masukkan diskon (%) : ");
            int diskon = input.nextInt();
            input.nextLine();
            pizzaBaru = new PizzaSpesial(nama, ukuran, harga, diskon);
        } else {
            System.out.println("Pilihan tidak valid, otomatis dibuat sebagai Pizza Biasa.");
            pizzaBaru = new PizzaBiasa(nama, ukuran, harga);
        }

        daftarPizza.add(pizzaBaru);
        System.out.println("Pizza berhasil ditambahkan!");
    }

    static void lihatPizza() {
        if (daftarPizza.isEmpty()) {
            System.out.println("Belum ada menu pizza.");
            return;
        }

        System.out.println("\n--- Daftar Menu Pizza ---");
        for (int i = 0; i < daftarPizza.size(); i++) {
            System.out.print(i + ". ");
            daftarPizza.get(i).tampilInfo();
        }
    }

    static void updatePizza() {
        lihatPizza();
        if (daftarPizza.isEmpty()) return;

        System.out.print("\nMasukkan index pizza yang ingin diupdate: ");
        int index = input.nextInt();
        input.nextLine();

        if (index < 0 || index >= daftarPizza.size()) {
            System.out.println("Index tidak valid!");
            return;
        }

        System.out.print("Nama Pizza baru     : ");
        String nama = input.nextLine();
        System.out.print("Ukuran baru         : ");
        String ukuran = input.nextLine();
        System.out.print("Harga baru          : ");
        int harga = input.nextInt();
        input.nextLine();

        Pizza p = daftarPizza.get(index);
        p.setNamaPizza(nama);
        p.setUkuran(ukuran);
        p.setHarga(harga);

        System.out.println("Pizza berhasil diupdate!");
    }

    static void hapusPizza() {
        lihatPizza();
        if (daftarPizza.isEmpty()) return;

        System.out.print("\nMasukkan index pizza yang ingin dihapus: ");
        int index = input.nextInt();
        input.nextLine();

        if (index < 0 || index >= daftarPizza.size()) {
            System.out.println("Index tidak valid!");
            return;
        }

        daftarPizza.remove(index);
        System.out.println("Pizza berhasil dihapus!");
    }

    // ==================== MENU PESANAN ====================

    static void tambahPesanan() {
        if (daftarPizza.isEmpty()) {
            System.out.println("Tidak ada menu pizza yang tersedia. Tambahkan menu dulu!");
            return;
        }

        System.out.println("\n--- Tambah Pesanan ---");
        System.out.print("Nama Customer : ");
        String namaCustomer = input.nextLine();

        lihatPizza();   // tampilkan menu dengan polymorphism

        System.out.print("\nPilih index pizza yang dipesan: ");
        int indexPizza = input.nextInt();
        input.nextLine();

        if (indexPizza < 0 || indexPizza >= daftarPizza.size()) {
            System.out.println("Index pizza tidak valid!");
            return;
        }

        System.out.print("Jumlah pesanan : ");
        int jumlah = input.nextInt();
        input.nextLine();

        Pizza pizzaDipilih = daftarPizza.get(indexPizza);

        Pesanan pesananBaru = new Pesanan(namaCustomer, pizzaDipilih, jumlah);
        daftarPesanan.add(pesananBaru);

        System.out.println("Pesanan berhasil ditambahkan!");
    }

    static void lihatPesanan() {
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        System.out.println("\n--- Daftar Pesanan ---");
        for (int i = 0; i < daftarPesanan.size(); i++) {
            System.out.println("Pesanan ke-" + (i + 1) + ":");
            daftarPesanan.get(i).tampilInfoPesanan();   // Method baru di Pesanan
        }
    }
}