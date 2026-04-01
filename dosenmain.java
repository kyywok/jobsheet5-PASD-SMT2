import java.util.Scanner;

public class dosenmain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        datadosen04 list = new datadosen04();

        int pilih;

        do {
            System.out.println("Pilih 1 - 5");
            System.out.println("1. Tambah Data Dosen");
            System.out.println("2. Tampil Data");
            System.out.println("3. Sorting ASC (Usia muda -> tua)");
            System.out.println("4. Sorting DSC (Usia tua -> muda)");
            System.out.println("5. Insertion Sort (ASC)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Kode  : ");
                    String kode = sc.nextLine();
                    System.out.print("Nama  : ");
                    String nama = sc.nextLine();
                    System.out.print("Jenis Kelamin (true=L / false=P): ");
                    boolean jk = sc.nextBoolean();
                    System.out.print("Usia  : ");
                    int usia = sc.nextInt();
                    sc.nextLine();
                    Dosen d = new Dosen(kode, nama, jk, usia);
                    list.tambah(d);
                    break;
                case 2:
                    list.tampil();
                    break;
                case 3:
                    list.sortingASC();
                    System.out.println("Data diurutkan ASC (muda → tua)");
                    list.tampil();
                    break;
                case 4:
                    list.sortingDSC();
                    System.out.println("Data diurutkan DSC (tua → muda)");
                    list.tampil();
                    break;
                case 5:
                    list.insertionSort();
                    System.out.println("Data diurutkan Insertion Sort ASC");
                    list.tampil();
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 0);
    }
}
