# TeamAssignment2: Playlist Musik dengan Array

Tugas Kelompok 2 COSC6025 Data Structures and Algorithm Analysis.

## Cara Menjalankan

```bash
make run     # compile lalu jalankan
make quick   # jalankan langsung tanpa compile (Java 11+)
make clean   # hapus folder out/
```

## Analisis Kompleksitas Operasi

Keterangan: `n` adalah jumlah lagu di playlist. Array `lagu` berukuran tetap 10, dan slot yang kosong bernilai `null`.

| Operasi | Kompleksitas | Penjelasan |
|---|---|---|
| Traversal (`tampilkanSemuaLagu`) | O(n) | Perulangan berjalan dari indeks 0 dan berhenti saat bertemu slot `null`. Setiap lagu dikunjungi satu kali untuk memanggil `tampilkanInfo()`, jadi jumlah langkah sebanding dengan banyaknya lagu. |
| Searching (`cariLagu`, linear search) | Best: O(1), Worst: O(n) | Judul dibandingkan satu per satu dari indeks 0. Kalau lagu ada di indeks pertama, pencarian langsung selesai. Kalau lagu ada di posisi terakhir atau tidak ada, semua lagu harus diperiksa. Rata-ratanya sekitar n/2 perbandingan, yang tetap ditulis O(n). |
| Insertion (`tambahLagu`) | O(n) | Sebelum menambah, program mengecek apakah array penuh dengan `allMatch(Objects::nonNull)` yang memeriksa seluruh elemen array. Setelah itu program mencari slot `null` pertama dengan perulangan dari indeks 0, yang posisinya ada di indeks ke-n. Kedua langkah ini bergantung pada ukuran data, sehingga kompleksitasnya O(n). Kalau jumlah lagu disimpan di variabel penghitung, slot kosong bisa langsung diakses dan insertion menjadi O(1). |
| Deletion (`hapusLagu`) | O(n) | Ada dua tahap. Pertama, indeks lagu dicari dengan linear search (paling banyak n langkah). Kedua, isi array disalin ke array baru `replacements`: elemen sebelum indeks yang dihapus disalin apa adanya, dan elemen sesudahnya digeser satu posisi ke kiri supaya data tetap rapat. Penyalinan ini menelusuri seluruh array, jadi totalnya O(n). |

### Space complexity

- Traversal, searching, dan insertion hanya memakai beberapa variabel bantu, jadi ruang tambahannya O(1).
- Deletion membuat array baru `replacements` berukuran sama dengan array asli, jadi ruang tambahannya O(n). Kalau penggeseran dilakukan langsung di array `lagu` (in-place), ruang tambahannya bisa ditekan menjadi O(1).

### Catatan

Kapasitas array dibatasi 10, jadi dalam praktik semua operasi berjalan sangat cepat. Analisis Big O tetap ditulis dalam `n` karena yang dilihat adalah bagaimana waktu eksekusi bertambah seiring bertambahnya data, dan hasilnya tetap berlaku kalau kapasitas array diperbesar.
