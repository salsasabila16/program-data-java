import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class MainDataMahasiswa {
    private static DataMahasiswa head = null; 
    private static int jumlahData = 0; 
    private static final int KAPASITAS_MAKSIMAL = 5;

    public static void main(String[] args) {
        Scanner inputan = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n--- Menu Data Mahasiswa ---");
            System.out.println("1. Push data mahasiswa");
            System.out.println("2. Menampilkan semua daftar");
            System.out.println("3. Pop semua data mahasiswa.");
            System.out.println("4. Keluar dari program");
            System.out.print("Masukkan pilihanmu: ");

            while (!inputan.hasNextInt()) {
                System.out.print("Masukin angka aja ya buat pilihan: ");
                inputan.next();
            }
            pilihan = inputan.nextInt();
            inputan.nextLine(); 

            switch (pilihan) {
                case 1:
                    tambahData(inputan);
                    break;
                case 2:
                    tampilkanData();
                    break;
                case 3:
                    hapusSemuaData();
                    break;
                case 4:
                    System.out.println("Sudah selesai sampai jumpa lagi!");
                    break;
                default:
                    System.out.println("Pilihanmu salah. Coba lagi, ya.");
            }
        } while (pilihan != 4);

        inputan.close();
    }

    private static void tambahData(Scanner input) {
        if (jumlahData >= KAPASITAS_MAKSIMAL) {
            System.out.println("Maaf, database udah penuh (maksimal " + KAPASITAS_MAKSIMAL + " data).");
            return;
        }

        System.out.print("Masukkan NIM maksimal 10 angka: ");
        String nim = input.nextLine().trim();
        if (nim.length() > 10) {
            System.out.println("NIM kepanjangan, dipotong jadi 10 angka.");
            nim = nim.substring(0, 10);
        }

        System.out.print("Masukkan Nama maksimal 30 karakter: ");
        String nama = input.nextLine().trim();
        if (nama.length() > 30) {
            System.out.println("Nama kepanjangan, dipotong jadi 30 karakter.");
            nama = nama.substring(0, 30);
        }

        System.out.print("Masukkan Jurusan maksimal 50 karakter: ");
        String jurusan = input.nextLine().trim();
        if (jurusan.length() > 50) {
            System.out.println("Jurusan kepanjangan, dipotong jadi 50 karakter.");
            jurusan = jurusan.substring(0, 50);
        }

        DataMahasiswa nodeBaru = new DataMahasiswa(nim, nama, jurusan);
        nodeBaru.next = head;
        head = nodeBaru;
        jumlahData++;
        System.out.println("Data mahasiswa berhasil ditambahkan. ");
    }

    private static void tampilkanData() {
        if (head == null) {
            System.out.println("Database masih kosong. Belum ada data nih.");
            return;
        }

        ArrayList<DataMahasiswa> daftarMahasiswa = new ArrayList<>();
        DataMahasiswa sekarang = head;
        while (sekarang != null) {
            daftarMahasiswa.add(sekarang);
            sekarang = sekarang.next;
        }

        Collections.sort(daftarMahasiswa, Comparator.comparing(m -> m.nim));

        System.out.println("\n-- Daftar Mahasiswa (diurutkan berdasarkan NIM) --");
        for (DataMahasiswa data : daftarMahasiswa) {
            System.out.println("NIM: " + data.nim + ", Nama: " + data.nama + ", Jurusan: " + data.jurusan);
        }
    }

    private static void hapusSemuaData() {
        if (head == null) {
            System.out.println("Database sudah bersih.");
            return;
        }
        
        head = null;
        jumlahData = 0;
        System.out.println("Semua data mahasiswa berhasil dihapus data mahasiswa kembali kosong.");
    }
}