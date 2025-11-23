public class Mahasiswa {
    private String nim;
    private String nama;
    private Buku[] daftarBuku; 
    private int jumlahBuku;
    private final int MAX_BUKU = 100; 

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.daftarBuku = new Buku[MAX_BUKU]; 
        this.jumlahBuku = 0; 
    }

    public void pinjam(Buku buku) {
        if (jumlahBuku < MAX_BUKU){
            daftarBuku[jumlahBuku] = buku;
            jumlahBuku++; 
        } else {
            System.out.println("Anda telah mencapai batas maksimum peminjaman buku.");
        }
    }

    public void tampilkanDataPeminjaman() {
        System.out.println("========================================================================================");
        System.out.println("Nim  : " + this.nim);
        System.out.println("Nama : " + this.nama);
        System.out.println("----------------------------------------------------------------------------------------");
        System.out.printf("| %-3s | %-30s | %-45s |\n", "No", "Isbn", "Judul");
        System.out.println("----------------------------------------------------------------------------------------");
        
        for (int i = 0; i < jumlahBuku; i++) {
            Buku b = daftarBuku[i];
            System.out.printf("| %-3d | %-30s | %-45s |\n", (i + 1), b.getIsbn(), b.getJudul());
        }
        System.out.println("----------------------------------------------------------------------------------------");
    }
}