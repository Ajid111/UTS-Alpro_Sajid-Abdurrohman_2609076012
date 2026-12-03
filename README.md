# UTS-Alpro_Sajid-Abdurrohman_2609076012
Sistem Kalkulator Tradisional Sempoa

Latar Belakang 
Sempoa adalah alat hitung tradisional yang menggunakan manik-manik yang digeser pada batang-batang untuk menyatakan bilangan. Setiap batang mewakili satu nilai tempat (satuan, puluhan, ratusan, dan seterusnya), sehingga pengguna dilatih memahami konsep nilai tempat sekaligus berhitung tanpa kalkulator elektronik. Karena sifatnya yang visual dan mudah diraba, sempoa banyak dipakai sebagai alat bantu belajar berhitung. Bagi pemula, memahami cara membaca nilai sebuah sempoa dan cara memindahkan manik sering membutuhkan latihan berulang, sedangkan alat fisiknya tidak selalu tersedia. Program komputer dapat mensimulasikan sempoa sehingga pengguna dapat berlatih kapan saja, melihat nilai yang terbentuk secara langsung, dan memeriksa hasil perhitungannya. Oleh karena itu dibuat Sistem Sempoa Kalkulator Tradisional berbasis Java dengan antarmuka grafis (GUI) menggunakan Swing. Program menggambarkan sempoa dengan 9 batang, memungkinkan manik digeser dengan klik mouse, dan dapat dipakai sebagai kalkulator untuk penjumlahan, pengurangan, perkalian, dan pembagian. Pembuatan program ini juga menjadi sarana menerapkan konsep algoritma, pseudocode, flowchart, input-output, operator, percabangan, perulangan, dan validasi input.

Algoritma
1.	Mulai.
2.	Buat sempoa dengan 9 batang, semua manik di posisi awal (nilai 0).
3.	Pengguna memasang angka A, dengan klik manik atau input angka.
4.	Pengguna memilih operator (+, −, ×, ÷).
5.	Simpan A, lalu kosongkan sempoa.
6.	Pengguna memasang angka B di sempoa.
7.	Pengguna menekan "=".
8.	Baca nilai B dari sempoa.
9.	Jika operator ÷ dan B = 0, tampilkan error "tidak bisa dibagi nol", lalu kembali ke langkah 6.
10.	Hitung hasil = A operator B.
11.	Jika hasil > 999.999.999, tampilkan error kapasitas, lalu kembali ke langkah 6.
12.	Pasang hasil ke sempoa: tiap digit dipecah menjadi manik atas (digit ≥ 5) dan manik bawah (digit mod 5).
13.	Tampilkan hasil dan penjabarannya, lalu selesai.



Flowchart 


<img width="533" height="1253" alt="image" src="https://github.com/user-attachments/assets/f8e1fd17-7fab-4222-add0-b42a224a368b" />





