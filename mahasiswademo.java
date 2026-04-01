import java.util.Scanner;

public class mahasiswademo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        mahasiswaberprestasi04 list = new mahasiswaberprestasi04();
        System.out.print("masukkan jumlah : ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < jumlah; i++) {
            System.out.println("Data mahasiswa ke-" + (i + 1));
            System.out.print("nim   : ");
            String nim = sc.nextLine();
            System.out.print("nama  : ");
            String nama = sc.nextLine();
            System.out.print("kelas : ");
            String kelas = sc.nextLine();
            System.out.print("ipk   : ");
            double ipk = sc.nextDouble();
            sc.nextLine();

            mahasiswa04 m = new mahasiswa04(nim, nama, kelas, ipk);
            list.tambah(m);
        }

        System.out.println("data mahasiswa sebelum sorting");
        list.tampil();

        System.out.println("data mahasiswa setelah sorting berdasarkan IPK (DESC)");
        list.bubblesort();
        list.tampil();

        System.out.println("data yang sudah terurut menggunakan INSERTION SORT (ASC)");
        list.insertionsort();
        list.tampil();
    }
}
