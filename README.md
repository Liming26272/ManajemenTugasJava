# Inventaris - System Management & Draf Tugas Kuliah

## Struktur Project
```
inventaris/
├── src/
│   └── id/ac/kampus/inventaris/
│       ├── main/
│       │   └── Application.java       # Entry point aplikasi
│       ├── entity/
│       │   └── Tugas.java             # Model data tugas
│       └── dao/
│           ├── TugasDAO.java          # Interface DAO
│           └── impl/
│               └── TugasDAOImpl.java  # Implementasi DAO (JDBC)
├── db.properties                      # Konfigurasi koneksi database
├── schema.sql                         # DDL pembuatan tabel
└── README.md
```

## Cara Setup

### 1. Persiapan Database
- Jalankan `schema.sql` di MySQL/MariaDB Anda:
  ```sql
  SOURCE schema.sql;
  ```

### 2. Konfigurasi db.properties
Edit file `db.properties` sesuai konfigurasi database Anda:
```properties
db.url=jdbc:mysql://localhost:3306/inventaris_db
db.user=root
db.password=password_anda
```

### 3. Tambahkan JDBC Driver
Download MySQL Connector/J dan tambahkan ke classpath saat compile/run.

### 4. Compile & Jalankan
```bash
# Compile
javac -cp .;mysql-connector-j.jar -d out src/id/ac/kampus/inventaris/**/*.java src/id/ac/kampus/inventaris/main/Application.java

# Jalankan (pastikan db.properties ada di direktori kerja)
java -cp out;mysql-connector-j.jar id.ac.kampus.inventaris.main.Application
```

## Fitur Aplikasi
1. **Tambah Agenda Tugas** — Input ID unik, judul, dan sisa hari pengumpulan
2. **Tampilkan Semua Tugas** — Lihat daftar seluruh tugas yang tercatat
3. **Edit Tugas & Upload Draf** — Update judul, sisa hari, dan path file draf
4. **Hapus Tugas** — Hapus tugas berdasarkan ID
5. **Keluar** — Tutup aplikasi

## Perbaikan yang Dilakukan
| Masalah | Perbaikan |
|---|---|
| `new Scanner(System.class)` — argumen salah | Diganti `new Scanner(System.in)` |
| `scanner.nextInt()` menyebabkan bug newline | Semua input pakai `scanner.nextLine()` + `Integer.parseInt()` |
| Tidak ada validasi input non-angka untuk menu & hari | Ditambah `try-catch NumberFormatException` |
| Tidak ada handling pilihan menu di luar 1-5 | Ditambah blok `else` dengan pesan error |
| `\n` di `printf` tidak portable | Diganti `%n` |
