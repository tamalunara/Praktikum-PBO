package pertemuan8;

import java.util.Scanner;

public class BidangHitam {
    private double panjang;
    private double lebar;

    public BidangHitam() {
    }

    public BidangHitam(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double hitungLuas() {
        return panjang * lebar;
    }

    // Method dengan konsep objek sebagai parameter
    public double hitungLuasArsiran(BidangHitam bidangDalam) {
        return this.hitungLuas() - bidangDalam.hitungLuas();
    }

    public void jalankan(Scanner input) {
        System.out.println("=== 5. Luas Bidang Berwarna Hitam (Objek sebagai Parameter) ===");

        // Nilai default sesuai gambar: luar (10 x 5), dalam (8 x 4)
        BidangHitam bidangLuar = new BidangHitam(10, 5);
        BidangHitam bidangDalam = new BidangHitam(8, 4);

        double luasHitam = bidangLuar.hitungLuasArsiran(bidangDalam);

        System.out.println("Luas bidang luar (10 x 5) = " + bidangLuar.hitungLuas());
        System.out.println("Luas bidang dalam (8 x 4) = " + bidangDalam.hitungLuas());
        System.out.println("Luas bidang berwarna hitam = " + luasHitam);
    }
}