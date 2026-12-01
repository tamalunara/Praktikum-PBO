package pertemuan8;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean jalan = true;

        Faktorial soal1 = new Faktorial();
        Pangkat soal2 = new Pangkat();
        KonversiBiner soal3 = new KonversiBiner();
        Kasir soal4 = new Kasir();
        BidangHitam soal5 = new BidangHitam();
        RataRataNilai soal6 = new RataRataNilai();
        BarisanGeometri soal7 = new BarisanGeometri();

        do {
            System.out.println("====================================================");
            System.out.println("     LATIHAN PRAKTIKUM KELAS & OBJEK LANJUTAN");
            System.out.println("====================================================");
            System.out.println("1. Nilai Faktorial");
            System.out.println("2. Nilai Berpangkat");
            System.out.println("3. Bilangan Bulat ke Biner");
            System.out.println("4. Program Kasir (Overload Constructor)");
            System.out.println("5. Luas Bidang Hitam (Objek sebagai Parameter)");
            System.out.println("6. Rata-rata Nilai (Objek sebagai Nilai Kembali)");
            System.out.println("7. Barisan {6, 12, 24, 48, 96} (Pass-by-Reference)");
            System.out.println("0. Keluar");
            System.out.println("----------------------------------------------------");
            System.out.print("Pilih menu (0-7): ");

            int pilihan = input.nextInt();
            System.out.println();

            switch (pilihan) {
                case 1 -> soal1.jalankan(input);
                case 2 -> soal2.jalankan(input);
                case 3 -> soal3.jalankan(input);
                case 4 -> soal4.jalankan(input);
                case 5 -> soal5.jalankan(input);
                case 6 -> soal6.jalankan(input);
                case 7 -> soal7.jalankan();
                case 0 -> jalan = false;
                default -> System.out.println("Pilihan tidak valid.");
            }

            System.out.println();
        } while (jalan);

        System.out.println("Program selesai.");
        input.close();
    }
}