package id.ac.kampus.inventaris.main;

import id.ac.kampus.inventaris.dao.TugasDAO;
import id.ac.kampus.inventaris.dao.impl.TugasDAOImpl;
import id.ac.kampus.inventaris.entity.Tugas;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        TugasDAO dao = new TugasDAOImpl();
        Scanner scanner = new Scanner(System.in); // FIX: System.class -> System.in

        while (true) {
            System.out.println("\n=== SYSTEM MANAGEMENT & DRAF TUGAS KULIAH ===");
            System.out.println("1. Tambah Agenda Tugas");
            System.out.println("2. Tampilkan Semua Tugas");
            System.out.println("3. Edit Tugas & Upload Draf");
            System.out.println("4. Hapus Tugas");
            System.out.println("5. Keluar");
            System.out.print("Pilih Menu: ");

            int pilihan;
            try {
                pilihan = Integer.parseInt(scanner.nextLine().trim()); // FIX: hindari bug nextInt + nextLine
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Masukkan angka yang valid!");
                continue;
            }

            try {
                if (pilihan == 1) {
                    System.out.print("Masukkan ID Tugas (Harus Unik): ");
                    String id = scanner.nextLine();

                    if (!dao.isIdUnik(id)) {
                        System.out.println("[VALIDASI GAGAL] ID Tugas sudah terpakai dan wajib unik!");
                        continue;
                    }

                    System.out.print("Masukkan Judul Tugas: ");
                    String judul = scanner.nextLine();
                    System.out.print("Masukkan Sisa Waktu Pengumpulan (Hari): ");
                    int hari;
                    try {
                        hari = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Sisa hari harus berupa angka!");
                        continue;
                    }

                    if (hari < 0) {
                        System.out.println("[VALIDASI GAGAL] Sisa waktu tugas tidak boleh bernilai minus!");
                        continue;
                    }

                    dao.tambah(new Tugas(id, judul, hari, "Belum ada file draf"));
                    System.out.println("[SUKSES] Agenda tugas berhasil dicatat!");

                } else if (pilihan == 2) {
                    System.out.println("\n--- DAFTAR MONITORING JADWAL TUGAS ---");
                    List<Tugas> list = dao.lihatSemua();
                    if (list.isEmpty()) {
                        System.out.println("Kosong. Tidak ada tanggungan tugas!");
                    }
                    for (Tugas t : list) {
                        System.out.printf("ID: %s | Judul: %s | Sisa: %d Hari | Lokasi Draf: %s%n",
                            t.getIdTugas(), t.getJudulTugas(), t.getSisaHari(), t.getPathFile());
                    }

                } else if (pilihan == 3) {
                    System.out.print("Masukkan ID Tugas yang mau dikelola: ");
                    String id = scanner.nextLine();
                    if (dao.isIdUnik(id)) { // isIdUnik == true berarti ID belum ada di DB
                        System.out.println("[ERROR] ID Tugas tidak ditemukan!");
                        continue;
                    }
                    System.out.print("Masukkan Judul Baru: ");
                    String judul = scanner.nextLine();
                    System.out.print("Update Sisa Hari: ");
                    int hari;
                    try {
                        hari = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Sisa hari harus berupa angka!");
                        continue;
                    }

                    if (hari < 0) {
                        System.out.println("[VALIDASI GAGAL] Sisa hari tidak boleh minus!");
                        continue;
                    }

                    System.out.print("Masukkan Path/Link File Pengumpulan Sementara: ");
                    String path = scanner.nextLine();

                    dao.ubah(new Tugas(id, judul, hari, path));
                    System.out.println("[SUKSES] Data tugas dan draf berhasil diperbarui!");

                } else if (pilihan == 4) {
                    System.out.print("Masukkan ID Tugas yang ingin dihapus: ");
                    String id = scanner.nextLine();
                    dao.hapus(id);
                    System.out.println("[SUKSES] Jadwal tugas berhasil dihapus dari sistem.");

                } else if (pilihan == 5) {
                    System.out.println("Keluar dari program. Terima kasih!");
                    break;

                } else {
                    System.out.println("[ERROR] Pilihan tidak valid. Masukkan angka 1-5.");
                }
            } catch (Exception e) {
                System.out.println("[CRASH] Terjadi kesalahan sistem: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
