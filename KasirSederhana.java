package com.mycompany.kasirsederhana;

import java.util.Scanner;

public class KasirSederhana {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namaFilm = "";
        int harga = 0;
        int jumlah;
        double total = 0;
        double diskon = 0;
        double totalBayar;

        System.out.println("=== PEMBELIAN TIKET BIOSKOP ===");

        boolean lanjut = true;
        int noFilm = 1;

        while (lanjut) {
            System.out.println("\n--- Daftar Film ---");
            System.out.println("1. Avengers: Endgame     - Rp 50.000");
            System.out.println("2. Spider-Man: No Way Home - Rp 45.000");
            System.out.println("3. Conjuring 3            - Rp 40.000");
            System.out.println("4. Frozen 2               - Rp 35.000");
            System.out.println("5. Fast & Furious 9       - Rp 55.000");

            System.out.print("Pilih nomor film: ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    namaFilm = "Avengers: Endgame";
                    harga = 50000;
                    break;
                case 2:
                    namaFilm = "Spider-Man: No Way Home";
                    harga = 45000;
                    break;
                case 3:
                    namaFilm = "Conjuring 3";
                    harga = 40000;
                    break;
                case 4:
                    namaFilm = "Frozen 2";
                    harga = 35000;
                    break;
                case 5:
                    namaFilm = "Fast & Furious 9";
                    harga = 55000;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    continue;
            }

            System.out.print("Masukkan jumlah tiket: ");
            jumlah = input.nextInt();

            double subtotal = harga * jumlah;
            total += subtotal;

            System.out.printf("%d. %s x %d = Rp %.0f\n", noFilm, namaFilm, jumlah, subtotal);
            noFilm++;

            System.out.print("\nBeli tiket lagi? (y/n): ");
            char jawab = input.next().charAt(0);
            if (jawab == 'n' || jawab == 'N') {
                lanjut = false;
            }
        }

        // Hitung diskon
        if (total >= 200000) {
            diskon = 0.10; // 10%
        } else if (total >= 100000) {
            diskon = 0.05; // 5%
        }

        totalBayar = total - (total * diskon);

        // Pilih metode pembayaran
        System.out.println("\n--- Metode Pembayaran ---");
        System.out.println("1. Bank Transfer");
        System.out.println("2. E-Wallet (Dana/OVO/Gopay)");
        System.out.println("3. Cash");
        System.out.print("Pilih metode pembayaran: ");
        int metode = input.nextInt();

        String metodeBayar = "";
        switch (metode) {
            case 1:
                metodeBayar = "Bank Transfer";
                break;
            case 2:
                metodeBayar = "E-Wallet";
                break;
            case 3:
                metodeBayar = "Cash";
                break;
            default:
                metodeBayar = "Tidak diketahui";
                break;
        }

         // Cetak struk
        System.out.println("\n=== STRUK PEMBELIAN TIKET BIOSKOP ===");
        System.out.printf("Total Harga Tiket : Rp %.0f\n", total);
        System.out.printf("Diskon            : %.0f%%\n", (diskon * 100));
        System.out.printf("Total Bayar       : Rp %.0f\n", totalBayar);
        System.out.println("Metode Pembayaran : " + metodeBayar);

        // Jika cash, minta uang pembayaran
        if (metode == 3) {
            System.out.print("\nMasukkan uang pembayaran: Rp ");
            double bayar = input.nextDouble();

            if (bayar < totalBayar) {
                System.out.println("Uang tidak cukup! Silakan bayar lebih.");
            } else {
                double kembalian = bayar - totalBayar;
                System.out.printf("Kembalian          : Rp %.0f\n", kembalian);
            }
        } else {
            System.out.println("\nSilakan selesaikan pembayaran melalui " + metodeBayar);
        }

        System.out.println("===============================");
        System.out.println("=== Selamat Menonton! ===");
    }
}
