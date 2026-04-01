public class Dosen {
    String kode;
    String nama;
    boolean jenisKelamin;
    int usia;

    Dosen(String kd, String nm, boolean jk, int us) {
        kode = kd;
        nama = nm;
        jenisKelamin = jk;
        usia = us;
    }

    void tampil() {
        System.out.println("koed: " + kode);
        System.out.println("nama: " + nama);
        System.out.println("jk: " + (jenisKelamin ? "Laki-laki" : "Perempuan"));
        System.out.println("usia: " + usia);
        System.out.println("---------------------------");
    }
}