-- DDL: Buat database dan tabel untuk aplikasi Tugas Kuliah
-- Jalankan script ini di MySQL/MariaDB sebelum menjalankan aplikasi

CREATE DATABASE IF NOT EXISTS inventaris_db;
USE inventaris_db;

CREATE TABLE IF NOT EXISTS tugas_kuliah (
    id_tugas    VARCHAR(50)  NOT NULL PRIMARY KEY,
    judul_tugas VARCHAR(255) NOT NULL,
    sisa_hari   INT          NOT NULL DEFAULT 0,
    path_file   VARCHAR(500) NOT NULL DEFAULT 'Belum ada file draf'
);
