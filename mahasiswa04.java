public class mahasiswa04 {
    String nim;
    String nama;
    String kelas;
    Double ipk;

    mahasiswa04() {
    }

    mahasiswa04(String nm, String name, String kls, Double ip) {
        nim = nm;
        nama = name;
        ipk = ip;
        kelas = kls;
    }

    void tampilinformasi() {
        System.out.println("nama: " + nama);
        System.out.println("nama: " + nim);
        System.out.println("nama: " + kelas);
        System.out.println("nama: " + ipk);
    }
}
