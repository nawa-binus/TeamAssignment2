import java.util.Scanner;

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

    }

    void tambahLagu() {

    }

    void hapusLagu() {

    }

    void cariLagu() {

    }

    void urutkanLaguBerdasarkanDurasi() {

    }
}


public class PlaylistArray {
    public void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PlayList playlist = new PlayList(scanner);
        Boolean shouldExit = false;

        String menu = """
            === MENU PLAYLIST MUSIK ===
            1. Tampilkan semua lagu
            2. Tambah lagu baru
            3. Hapus lagu berdasarkan judul
            4. Cari lagu berdasarkan judul
            5. Keluar""";

        while (!shouldExit) {
            System.out.println(menu);
            int option = scanner.nextInt();

            scanner.nextLine();// clear the remaining text

            switch (option) {
        	case 1:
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
