# TeamAssignment2: Playlist Musik dengan Array

Tugas Kelompok 2 COSC6025 Data Structures and Algorithm Analysis.

| Nama | NIM |
|------|-----|
| AGNESTI SHIFFA PERTIWI | 2902868296 |
| ANISHA MAHARANI KUSUMADEWI RONDI | 2902853924 |
| FAISAL FARHANSYAH | 2602297112 |
| I MADE NAWA ARIPURNA | 2902867431 |
| MUKSALMINA | 2902868232 |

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

## Fitur Tambahan: Sorting Berdasarkan Durasi (Soal 3)

Menu nomor 5 (`urutkanLaguBerdasarkanDurasi`) mengurutkan lagu dari durasi terpendek ke terpanjang (ascending) menggunakan **Bubble Sort**, lalu menampilkan daftar lagu sebelum dan sesudah diurutkan.

### Cara kerja

Bubble Sort membandingkan dua lagu yang bersebelahan. Kalau durasi lagu di kiri lebih panjang dari lagu di kanan, posisinya ditukar. Setiap satu putaran penuh, lagu terpanjang yang belum urut akan "naik" ke posisi paling belakang, seperti gelembung. Proses ini diulang sampai semua lagu urut.

### Mengapa Bubble Sort termasuk O(n²)

Bubble Sort memakai **dua perulangan bersarang**:

- Perulangan luar berjalan paling banyak `n - 1` putaran.
- Pada putaran ke-`i`, perulangan dalam membandingkan pasangan lagu bersebelahan sebanyak `n - 1 - i` kali, karena `i` lagu di bagian belakang sudah urut.

Pada kasus terburuk (lagu tersusun dari durasi terpanjang ke terpendek), total perbandingannya adalah:

```
(n-1) + (n-2) + ... + 2 + 1 = n(n-1)/2 = (n² - n)/2
```

Dalam notasi Big O, konstanta (`1/2`) dan suku yang lebih kecil (`n`) diabaikan, sehingga yang tersisa adalah suku dominan `n²`. Artinya, jika jumlah lagu menjadi 2 kali lipat, jumlah perbandingan kira-kira menjadi 4 kali lipat. Karena itu Bubble Sort termasuk kategori **O(n²)**.

| Kasus | Kompleksitas | Penjelasan |
|---|---|---|
| Worst case | O(n²) | Data terurut terbalik, setiap perbandingan menghasilkan pertukaran. |
| Average case | O(n²) | Data acak, rata-rata tetap membutuhkan dua perulangan bersarang. |
| Best case | O(n) | Data sudah urut. Putaran pertama tidak menukar apa pun, sehingga flag `adaPertukaran` menghentikan perulangan lebih awal. |
| Space | O(1) | Pengurutan dilakukan langsung di array `lagu` (in-place), hanya memakai satu variabel sementara untuk menukar elemen. |

Contoh dengan kapasitas penuh 10 lagu yang terurut terbalik: Bubble Sort melakukan 9 + 8 + ... + 1 = 45 perbandingan, sesuai rumus 10 × 9 / 2 = 45.
