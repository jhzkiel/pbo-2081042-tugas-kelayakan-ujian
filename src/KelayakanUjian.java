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
        boolean bukanDispensasi = !dispensasi;

        // Bukti short-circuit. Pada contoh (kehadiran 60, nilai tugas 80) cek berakhir di 0:
        //   x: sisi kiri (kehadiran >= 75) false, && sudah pasti false, jadi sisi kanan (cek++) tidak dijalankan.
        //   y: sisi kiri (nilaiTugas >= 60) true, || sudah pasti true, jadi sisi kanan (cek++) tidak dijalankan.
        // Kedua cek++ dilewati, jadi cek tetap 0. Kalau sisi kiri belum menentukan hasil, cek++ ikut jalan
        // dan cek bertambah (misalnya kehadiran 80, nilai tugas 50 membuat cek berakhir di 2).
        int cek = 0;
        boolean x = (kehadiran >= 75) && (cek++ >= 0);
        boolean y = (nilaiTugas >= 60) || (cek++ >= 0);

        System.out.println();
        System.out.println("===== KELAYAKAN UJIAN =====");
        System.out.println("Kehadiran   : " + kehadiran + "%");
        System.out.println("Nilai tugas : " + nilaiTugas);
        System.out.println("Dispensasi  : " + dispensasi);
        System.out.println();
        System.out.println("a (tanpa kurung)      : " + a);
        System.out.println("b (kurung precedence) : " + b);
        System.out.println("c (kurung digeser)    : " + c);
        System.out.println("!dispensasi           : " + bukanDispensasi);
        System.out.println("cek dipanggil         : " + cek);
    }
}
