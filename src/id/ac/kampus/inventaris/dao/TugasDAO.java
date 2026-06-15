package id.ac.kampus.inventaris.dao;

import id.ac.kampus.inventaris.entity.Tugas;
import java.util.List;

public interface TugasDAO {
    void tambah(Tugas tugas) throws Exception;
    List<Tugas> lihatSemua() throws Exception;
    void ubah(Tugas tugas) throws Exception;
    void hapus(String idTugas) throws Exception;
    boolean isIdUnik(String idTugas) throws Exception;
}
