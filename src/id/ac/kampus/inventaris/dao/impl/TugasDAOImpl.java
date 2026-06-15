package id.ac.kampus.inventaris.dao.impl;

import id.ac.kampus.inventaris.dao.TugasDAO;
import id.ac.kampus.inventaris.entity.Tugas;
import java.io.FileInputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class TugasDAOImpl implements TugasDAO {

    private Connection getConnection() throws Exception {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("db.properties")) {
            props.load(fis);
        }
        return DriverManager.getConnection(
            props.getProperty("db.url"),
            props.getProperty("db.user"),
            props.getProperty("db.password")
        );
    }

    @Override
    public void tambah(Tugas tugas) throws Exception {
        String sql = "INSERT INTO tugas_kuliah (id_tugas, judul_tugas, sisa_hari, path_file) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tugas.getIdTugas());
            ps.setString(2, tugas.getJudulTugas());
            ps.setInt(3, tugas.getSisaHari());
            ps.setString(4, tugas.getPathFile());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Tugas> lihatSemua() throws Exception {
        List<Tugas> list = new ArrayList<>();
        String sql = "SELECT * FROM tugas_kuliah";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Tugas(
                    rs.getString("id_tugas"),
                    rs.getString("judul_tugas"),
                    rs.getInt("sisa_hari"),
                    rs.getString("path_file")
                ));
            }
        }
        return list;
    }

    @Override
    public void ubah(Tugas tugas) throws Exception {
        String sql = "UPDATE tugas_kuliah SET judul_tugas = ?, sisa_hari = ?, path_file = ? WHERE id_tugas = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tugas.getJudulTugas());
            ps.setInt(2, tugas.getSisaHari());
            ps.setString(3, tugas.getPathFile());
            ps.setString(4, tugas.getIdTugas());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(String idTugas) throws Exception {
        String sql = "DELETE FROM tugas_kuliah WHERE id_tugas = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idTugas);
            ps.executeUpdate();
        }
    }

    @Override
    public boolean isIdUnik(String idTugas) throws Exception {
        String sql = "SELECT COUNT(*) FROM tugas_kuliah WHERE id_tugas = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, idTugas);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) == 0;
                }
            }
        }
        return false;
    }
}
