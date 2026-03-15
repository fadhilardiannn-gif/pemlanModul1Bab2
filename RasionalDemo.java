package PemlanModul1Bab2;

public class RasionalDemo {
    public static void main(String[] args) {
        Rasional R1 = new Rasional(1, 2);
        Rasional R2 = new Rasional(1, 3);

        System.out.println("R1.isRasional: " + R1.isRasional());
        System.out.println("R2.isRasional: " + R2.isRasional()); // Perbaikan: pakai R2
        System.out.println();

        System.out.println("R1 > R2  : " + R1.moreThan(R2));
        System.out.println("R1 < R2  : " + R1.lessThan(R2));
        System.out.println("R1 >= R2 : " + R1.moreThanOrEqual(R2));
        System.out.println("R1 <= R2 : " + R1.lessThanOrEqual(R2));
        System.out.println();

        System.out.print("R1 : "); R1.cetak();
        System.out.print("R2 : "); R2.cetak();
        System.out.println();

        R1.Sederhana();
        R2.Sederhana();

        System.out.print("R1 Sederhana : "); R1.cetak();
        System.out.print("R2 Sederhana : "); R2.cetak();
        System.out.println();

        System.out.println("Setelah dilakukan Cast ke double:");
        System.out.println("R1 : " + R1.Cast());
        System.out.println("R2 : " + R2.Cast());
        System.out.println();

        // Uji coba pengurangan
        R1.subtraction(R2);
        System.out.print("Nilai dari 'R1 - R2' : ");
        R1.cetak();

        // Uji coba perkalian
        R1.multiplication(R2);
        System.out.print("Nilai dari 'R1 * R2' : ");
        R1.cetak();
    }
}