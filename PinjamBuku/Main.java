import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String tambah = "y";

        System.out.println("APLIKASI PEMINJAMAN BUKU");
        System.out.print("Nomor Induk Mahasiswa: ");
        String nim = input.nextLine();
        System.out.print("Nama Mahasiswa: ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        while (tambah.equalsIgnoreCase("y")) {
            System.out.println("\nINPUT DATA BUKU YANG DIPINJAM");
            System.out.print("No ISBN: ");
            String isbn = input.nextLine();
            
            System.out.print("Judul: ");
            String judul = input.nextLine();

            Buku bukuBaru = new Buku(isbn, judul);
            mhs.pinjam(bukuBaru);

            System.out.print("Tambah buku lagi? (y/n): ");
            tambah = input.nextLine();
        }

        System.out.println("\n\n");
        mhs.tampilkanDataPeminjaman();
        
        input.close();
    }
}