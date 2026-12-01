package pertemuan8;

public class BarisanGeometri {
    private int[] deret;

    public BarisanGeometri() {
    }

    public BarisanGeometri(int[] deret) {
        this.deret = deret;
    }

    // Pass-by-reference: array yang diteruskan diubah langsung isinya
    public void generateBarisan(int[] target, int nilaiAwal, int pengali) {
        if (target == null || target.length == 0) {
            return;
        }
        target[0] = nilaiAwal;
        for (int i = 1; i < target.length; i++) {
            target[i] = target[i - 1] * pengali;
        }
    }

    public void jalankan() {
        System.out.println("=== 7. Barisan Angka (Pass-by-Reference) ===");
        int[] angka = new int[5];

        BarisanGeometri bg = new BarisanGeometri(angka);
        bg.generateBarisan(angka, 6, 2);

        System.out.print("{");
        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i]);
            if (i < angka.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}