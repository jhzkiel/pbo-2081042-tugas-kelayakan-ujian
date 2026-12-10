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

        System.out.println();
        System.out.println("===== KELAYAKAN UJIAN =====");
        System.out.println("Kehadiran   : " + kehadiran + "%");
        System.out.println("Nilai tugas : " + nilaiTugas);
        System.out.println("Dispensasi  : " + dispensasi);
    }
}
