public class DataMahasiswa {
    String nim;
    String nama;
    String jurusan;
    DataMahasiswa next;

    public DataMahasiswa(String nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.next = null;
    }
}