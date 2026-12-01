package pertemuan8;

import java.util.Scanner;

public class Pangkat {
    private double basis;
    private int eksponen;

    public Pangkat() {
    }

    public Pangkat(double basis, int eksponen) {
        this.basis = basis;
        this.eksponen = eksponen;
    }

    public double hitungPangkat() {
        if (eksponen == 0) {
            return 1;
        }
        double hasil = 1;
        int absEksponen = Math.abs(eksponen);
        for (int i = 0; i < absEksponen; i++) {
            hasil *= basis;
        }
        return (eksponen < 0) ? (1.0 / hasil) : hasil;
    }

    public void jalankan(Scanner input) {
        System.out.println("=== 2. Program Bilangan Berpangkat ===");
        System.out.print("Masukkan basis: ");
        double b = input.nextDouble();
        System.out.print("Masukkan pangkat (eksponen): ");
        int e = input.nextInt();

        Pangkat p = new Pangkat(b, e);
        System.out.println("Hasil " + b + "^" + e + " = " + p.hitungPangkat());
    }
}