public class mahasiswaberprestasi04 {
    mahasiswa04[] listmhs = new mahasiswa04[5];
    int idx;

    void tambah(mahasiswa04 m) {
        if (idx < listmhs.length) {
            listmhs[idx] = m;
            idx++;
        } else {
            System.out.println("data sudah penuh");
        }
    }

    void tampil() {
        for (int i = 0; i < idx; i++) {
            listmhs[i].tampilinformasi();
            System.out.println("--------------------------");
        }
    }

    void bubblesort() {
        for (int i = 0; i < idx - 1; i++) {
            for (int j = 1; j < idx - i; j++) {
                if (listmhs[j].ipk > listmhs[j - 1].ipk) {
                    mahasiswa04 tmp = listmhs[j];
                    listmhs[j] = listmhs[j - 1];
                    listmhs[j - 1] = tmp;
                }
            }
        }
    }

    void insertionsort() {
        for (int i = 1; i < idx; i++) {
            mahasiswa04 temp = listmhs[i];
            int j = i;
            while (j > 0 && listmhs[j - 1].ipk > temp.ipk) {
                listmhs[j] = listmhs[j - 1];
                j--;
            }
            listmhs[j] = temp;
        }
    }
}
