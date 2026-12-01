package pertemuan8;

import java.util.Scanner;

public class KonversiBiner {
    private int desimal;

    public KonversiBiner() {
    }

    public KonversiBiner(int desimal) {
        this.desimal = desimal;
    }

    public String keBiner() {
        if (desimal == 0) {
            return "0";
        }
        return Integer.toBinaryString(desimal);
    }

    public void jalankan(Scanner input) {
        System.out.println("=== 3. Konversi Bilangan Bulat ke Biner ===");
        System.out.print("Masukkan bilangan bulat: ");
        int angka = input.nextInt();

        KonversiBiner kb = new KonversiBiner(angka);
        System.out.println("Biner dari " + angka + " adalah: " + kb.keBiner());
    }
}