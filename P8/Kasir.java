package pertemuan8;

import java.util.Scanner;

public class Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskonPersen;

    public Kasir() {
    }

    // 1. Hanya harga barang saja (jumlah = 1, diskon = 0)
    public Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskonPersen = 0;
    }

    // 2. Harga barang dan jumlah barang (diskon = 0)
    public Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskonPersen = 0;
    }

    // 3. Data lengkap (harga barang, jumlah barang, diskon %)
    public Kasir(double hargaBarang, int jumlahBarang, double diskonPersen) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskonPersen = diskonPersen;
    }

    public double hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * (diskonPersen / 100.0);
        return subtotal - potongan;
    }

    public void tampilkanStruk(String mode) {
        System.out.println("[" + mode + "] Harga: " + hargaBarang
                + ", Jumlah: " + jumlahBarang
                + ", Diskon: " + diskonPersen + "%"
                + " -> Total Bayar: " + hitungTotal());
    }

    public void jalankan(Scanner input) {
        System.out.println("=== 4. Program Kasir (Overload Constructor) ===");
        System.out.print("Masukkan harga barang: ");
        double harga = input.nextDouble();
        System.out.print("Masukkan jumlah barang: ");
        int jumlah = input.nextInt();
        System.out.print("Masukkan diskon (%): ");
        double diskon = input.nextDouble();

        Kasir k1 = new Kasir(harga);
        Kasir k2 = new Kasir(harga, jumlah);
        Kasir k3 = new Kasir(harga, jumlah, diskon);

        System.out.println("\n--- Hasil Perhitungan ---");
        k1.tampilkanStruk("1 Parameter (Harga saja)");
        k2.tampilkanStruk("2 Parameter (Harga & Jumlah)");
        k3.tampilkanStruk("3 Parameter (Lengkap + Diskon)");
    }
}