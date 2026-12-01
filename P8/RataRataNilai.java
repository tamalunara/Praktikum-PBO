package pertemuan8;

import java.util.Scanner;

public class RataRataNilai {
    private double[] nilai;
    private double rataRata;

    public RataRataNilai() {
    }

    public RataRataNilai(double[] nilai) {
        this.nilai = nilai;
    }

    public double getRataRata() {
        return rataRata;
    }

    public void setRataRata(double rataRata) {
        this.rataRata = rataRata;
    }

    // Method yang mengembalikan objek RataRataNilai
    public RataRataNilai hitungRataRataObjek() {
        double total = 0;
        if (nilai != null && nilai.length > 0) {
            for (double v : nilai) {
                total += v;
            }
            this.rataRata = total / nilai.length;
        } else {
            this.rataRata = 0;
        }
        return this;
    }

    public void jalankan(Scanner input) {
        System.out.println("=== 6. Rata-rata Nilai (Objek sebagai Nilai Kembali) ===");
        System.out.print("Masukkan jumlah data nilai: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah data harus lebih dari 0.");
            return;
        }

        double[] data = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nilai ke-" + (i + 1) + ": ");
            data[i] = input.nextDouble();
        }

        RataRataNilai objInput = new RataRataNilai(data);
        RataRataNilai hasilObj = objInput.hitungRataRataObjek();

        System.out.println("Rata-rata dari " + n + " nilai tersebut adalah: " + hasilObj.getRataRata());
    }
}