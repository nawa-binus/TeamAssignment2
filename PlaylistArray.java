
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;
import java.util.function.Supplier;

class Lagu {
    private String judul;
    private String artis;
    private double durasi;    // dalam menit, contoh 3.5 = 3 menit 30 detik

    // Constructor untuk membuat objek lagu dengan judul, artis, dan durasi
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter: mengembalikan nilai atribut tanpa membuka akses langsung ke atribut
    public String getJudul() {
        return this.judul;
    }

    public String getArtis() {
        return this.artis;
    }

    public double getDurasi() {
        return this.durasi;
    }

    // Setter: mengubah nilai atribut lewat method, bukan lewat akses langsung
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Menampilkan informasi lengkap lagu: judul, artis, dan durasi
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.printf("Durasi : %.2f menit%n", durasi);
    }
}

/**
 * PlayList
 */
class PlayList {
    private Lagu[] lagu = new Lagu[10];
    private Scanner scanner;

    PlayList(Scanner scanner) {
        this.scanner = scanner;
    }

    void tampilkanSemuaLagu() {
        if (Objects.isNull(this.lagu[0])) {
            System.out.println("Tidak ada lagu!\n\n");
            return;
        }

        for (Lagu lagu: this.lagu) {
            if (Objects.isNull(lagu)) {
                return;
            }

            lagu.tampilkanInfo();
            System.out.println("|-----------------------> \n");
        }
    }

    void tambahLagu() {
        if (Arrays.stream(this.lagu).allMatch(Objects::nonNull)) {
            System.out.println("Penyimpanan tidak cukup!\n\n");
            return;
        }

        for (int i = 0; i < this.lagu.length; i++) {
            if(Objects.isNull(this.lagu[i])) {
                System.out.print("Masukkan Judul: ");
                String title = SafeInput.call(this.scanner, () -> {
                    return this.scanner.nextLine().strip();
                });

                System.out.print("Masukkan Artis  : ");
                String artist = SafeInput.call(this.scanner, () -> {
                    return this.scanner.nextLine().strip();
                });

                System.out.print("Masukkan Durasi dalam menit  : ");
                Double duration = SafeInput.call(this.scanner, () -> {
                    return this.scanner.nextDouble();
                });

                Lagu l = new Lagu(title, artist, duration);

                this.lagu[i] = l;
                break;
            }
        }
    }

    void hapusLagu() {
        if (Objects.isNull(this.lagu[0])) {
            System.out.println("Tidak ada lagu!\n\n");
            return;
        }

        System.out.print("Masukkan Judul: ");

        String title = SafeInput.call(this.scanner, () -> {
            return this.scanner.nextLine().strip();
        });

        int deletedIdx = -1;

        for(int i = 0; i < this.lagu.length; i++) {
            if(Objects.isNull(this.lagu[i])) {
                break;
            }


            if (this.lagu[i].getJudul().equals(title)) {
                deletedIdx = i;
                break;
            }
        }

        if (deletedIdx == -1) {
            System.out.println("Lagu tidak ditemukan! \n");
            return;
        }

        Lagu[] replacements = new Lagu[10];

        for (int i = 0; i < deletedIdx; i++) {
            replacements[i] = this.lagu[i];
        }

        for (int i = deletedIdx; i < this.lagu.length - 1; i++) {
            replacements[i] = this.lagu[i + 1];
        }

        this.lagu = replacements;

        System.out.println("Lagu berhasil dihapus!\n");

    }

    void cariLagu() {
        if (Objects.isNull(this.lagu[0])) {
            System.out.println("Tidak ada lagu!\n\n");
            return;
        }

        System.out.print("Masukkan Judul: ");

        String title = SafeInput.call(this.scanner, () -> {
            return this.scanner.nextLine().strip();
        });

        for(int i = 0; i < this.lagu.length; i++) {
            if(Objects.isNull(this.lagu[i])) {
                break;
            }


            if (this.lagu[i].getJudul().equals(title)) {
                System.out.println("Lagu ditemukan \n");

                this.lagu[i].tampilkanInfo();
                System.out.println("|-----------------------> \n");

                return ;
            }
        }

        System.out.println("Lagu tidak ditemukan! \n");
    }

    // Menampilkan daftar lagu satu baris per lagu, contoh:
    // 1. Perfect - Ed Sheeran (4.23 menit)
    // Kompleksitas: O(n)
    private void tampilkanDaftarRingkas(int n) {
        for (int i = 0; i < n; i++) {
            System.out.printf("%d. %s - %s (%.2f menit)%n",
                    i + 1, this.lagu[i].getJudul(), this.lagu[i].getArtis(), this.lagu[i].getDurasi());
        }
    }

    // Mengurutkan lagu berdasarkan durasi secara ascending (terpendek dulu)
    // menggunakan Bubble Sort, lalu menampilkan daftar sebelum dan sesudah diurutkan.
    //
    // Kompleksitas:
    // - Worst/average case O(n^2): ada dua perulangan bersarang. Total perbandingan
    //   pada kasus terburuk adalah (n-1) + (n-2) + ... + 1 = n(n-1)/2, sebanding dengan n^2.
    // - Best case O(n): jika data sudah urut, putaran pertama tidak menukar apa pun
    //   dan flag adaPertukaran menghentikan perulangan lebih awal.
    // - Space O(1): pengurutan dilakukan langsung di array (in-place).
    void urutkanLaguBerdasarkanDurasi() {
        // Hitung jumlah lagu. Slot null selalu di belakang karena hapusLagu()
        // menggeser elemen agar tetap rapat.
        int n = 0;
        while (n < this.lagu.length && Objects.nonNull(this.lagu[n])) {
            n++;
        }

        if (n == 0) {
            System.out.println("Tidak ada lagu!\n\n");
            return;
        }

        System.out.println("Sebelum diurutkan:");
        tampilkanDaftarRingkas(n);

        // Perulangan luar: setiap putaran membawa lagu terpanjang yang belum
        // urut ke posisi paling belakang.
        for (int i = 0; i < n - 1; i++) {
            boolean adaPertukaran = false;

            // Perulangan dalam: bandingkan pasangan lagu bersebelahan. Bagian
            // belakang sebanyak i elemen sudah urut, jadi tidak perlu dicek lagi.
            for (int j = 0; j < n - 1 - i; j++) {
                if (this.lagu[j].getDurasi() > this.lagu[j + 1].getDurasi()) {
                    // Tukar posisi jika lagu kiri lebih panjang dari lagu kanan
                    Lagu sementara = this.lagu[j];
                    this.lagu[j] = this.lagu[j + 1];
                    this.lagu[j + 1] = sementara;
                    adaPertukaran = true;
                }
            }

            // Tidak ada pertukaran dalam satu putaran berarti array sudah urut
            if (!adaPertukaran) {
                break;
            }
        }

        System.out.println("\nSesudah diurutkan berdasarkan durasi (ascending):");
        tampilkanDaftarRingkas(n);
        System.out.println();
    }
}

final class SafeInput {
    final public static <T> T call(Scanner sc, Supplier<T> fn) {
        long waitTime = 1000;
        while (true) {
            try {
                T result = fn.get();
                if (!(result instanceof String)) {
                    // Need to clean the stream if the data is not a string
                    sc.nextLine();
                }

                return result;
            } catch (java.util.InputMismatchException e) {
                sc.nextLine();

                System.out.println("Input tidak valid!\n\n");
                System.out.print("Coba input lagi: ");
                try {
                    Thread.sleep(waitTime);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt(); // Restore interrupted status
                }
            }
        }

    }
}


public class PlaylistArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PlayList playlist = new PlayList(scanner);
        Boolean shouldExit = false;

        String menu = """
            === MENU PLAYLIST MUSIK ===
            1. Tampilkan semua lagu
            2. Tambah lagu baru
            3. Hapus lagu berdasarkan judul
            4. Cari lagu berdasarkan judul
            5. Urutkan berdasarkan durasi
            6. Keluar""";



        while (!shouldExit) {
            System.out.println(menu);
            System.out.print("Masukkan pilihan: ");

            int option = SafeInput.call(scanner, () -> {
                return scanner.nextInt();
            });

            switch (option) {
        	case 1:
                playlist.tampilkanSemuaLagu();
        		break;
            case 2:
                playlist.tambahLagu();
                break;
            case 3:
                playlist.hapusLagu();
                break;
            case 4:
                playlist.cariLagu();
                break;
            case 5:
                playlist.urutkanLaguBerdasarkanDurasi();
                break;
        	default:
        	    shouldExit = true;
        		break;
            }
        }


        System.out.println("Bye!");

        scanner.close();
    }
}
