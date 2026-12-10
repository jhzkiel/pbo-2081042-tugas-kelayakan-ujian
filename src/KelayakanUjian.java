import java.util.Scanner;

public class KelayakanUjian {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Kehadiran (%)   : ");
        int kehadiran = in.nextInt();
        System.out.print("Nilai tugas     : ");
        int nilaiTugas = in.nextInt();
        System.out.print("Dispensasi      : ");
        boolean dispensasi = in.nextBoolean();

        // Hasil yang sama dengan a adalah b (diuji pada semua kombinasi input: a dan b selalu sama).
        // Versi c berbeda dari a, misalnya pada kehadiran 60, nilai tugas 80, dispensasi true:
        // a dan b true, tetapi c false, karena kurung memaksa || dihitung lebih dulu sehingga
        // dispensasi tidak lagi bisa menolong kehadiran yang kurang.
        // Kesimpulan: && mengikat lebih kuat daripada ||, jadi Java membaca a persis seperti b.
        boolean a = kehadiran >= 75 && nilaiTugas >= 60 || dispensasi;
        boolean b = (kehadiran >= 75 && nilaiTugas >= 60) || dispensasi;
        boolean c = kehadiran >= 75 && (nilaiTugas >= 60 || dispensasi);

        System.out.println();
        System.out.println("===== KELAYAKAN UJIAN =====");
        System.out.println("Kehadiran   : " + kehadiran + "%");
        System.out.println("Nilai tugas : " + nilaiTugas);
        System.out.println("Dispensasi  : " + dispensasi);
        System.out.println();
        System.out.println("a (tanpa kurung)      : " + a);
        System.out.println("b (kurung precedence) : " + b);
        System.out.println("c (kurung digeser)    : " + c);
    }
}
