package pertemuan8;

import java.util.Scanner;

public class Faktorial {
    private int angka;

    public Faktorial() {
    }

    public Faktorial(int angka) {
        this.angka = angka;
    }

    public long hitungFaktorial() {
        if (angka < 0) {
            return -1;
        }
        long hasil = 1;
        for (int i = 1; i <= angka; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public void jalankan(Scanner input) {
        System.out.println("=== 1. Program Faktorial ===");
        System.out.print("Masukkan bilangan bulat: ");
        int n = input.nextInt();

        Faktorial f = new Faktorial(n);
        long hasil = f.hitungFaktorial();

        if (hasil < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
        } else {
            System.out.println(n + "! = " + hasil);
        }
    }
}
