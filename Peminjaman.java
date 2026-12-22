import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Peminjaman {
    public static void main(String[] args) throws ParseException {
        Scanner input = new Scanner(System.in);
        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
        format.setLenient(false); // tolak tanggal seperti 32-13-2026

        System.out.print("No. Nasabah          : ");
        String noNasabah = input.nextLine();
        System.out.print("No. Peminjaman       : ");
        String noPeminjaman = input.nextLine();
        System.out.print("Tgl. Peminjaman      : ");
        Date tglPinjam = format.parse(input.nextLine());
        System.out.print("Jumlah Pinjaman      : ");
        int jumlahPinjaman = Integer.parseInt(input.nextLine());
        System.out.print("No. Pengembalian     : ");
        String noPengembalian = input.nextLine();
        System.out.print("Tgl. Pengembalian    : ");
        Date tglKembali = format.parse(input.nextLine());
        System.out.print("Jumlah Pengembalian  : ");
        int jumlahPengembalian = Integer.parseInt(input.nextLine());

        // selisih milidetik dibagi 86400000 (milidetik dalam sehari)
        int lamaSewa = (int) Math.round((tglKembali.getTime() - tglPinjam.getTime()) / 86400000.0);
        if (lamaSewa < 0) {
            System.out.println("Tanggal pengembalian tidak boleh sebelum tanggal peminjaman.");
            return;
        }

        int denda = 0;
        if (lamaSewa > 7) {
            denda = jumlahPinjaman * 5 / 100; 
        }

        int sisa = jumlahPengembalian - (jumlahPinjaman + denda);

        System.out.println("--------------------------------");
        System.out.println("Lama Sewa            : " + lamaSewa + " hari");
        System.out.println("Denda                : Rp " + denda);
        System.out.println("Jumlah Pengembalian  : Rp " + jumlahPengembalian);
        System.out.println("Sisa                 : Rp " + sisa);
    }
}