/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package model;

import config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;

public class TugasModel {

    // Menampilkan seluruh data tugas berdasarkan ID terkecil
    public ArrayList<Tugas> getAll(String keyword) throws SQLException {
        ArrayList<Tugas> daftar = new ArrayList<>();

        String sql = "SELECT t.*, k.nama_kategori "
                   + "FROM tugas t "
                   + "JOIN kategori k ON t.id_kategori = k.id_kategori "
                   + "WHERE t.judul LIKE ? "
                   + "ORDER BY t.id_tugas ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Tugas t = new Tugas();

                    t.setIdTugas(rs.getInt("id_tugas"));
                    t.setIdKategori(rs.getInt("id_kategori"));
                    t.setNamaKategori(rs.getString("nama_kategori"));
                    t.setJudul(rs.getString("judul"));
                    t.setDeskripsi(rs.getString("deskripsi"));
                    t.setTanggalMulai(rs.getString("tanggal_mulai"));
                    t.setDeadline(rs.getString("deadline"));
                    t.setStatus(rs.getString("status"));
                    t.setPrioritas(rs.getString("prioritas"));

                    daftar.add(t);
                }
            }
        }

        return daftar;
    }

    // Menambahkan tugas
    public void insert(Tugas t) throws SQLException {
        String sql = "INSERT INTO tugas "
                   + "(id_kategori, judul, deskripsi, tanggal_mulai, deadline, status, prioritas) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, t.getIdKategori());
            ps.setString(2, t.getJudul());
            ps.setString(3, t.getDeskripsi());
            ps.setString(4, t.getTanggalMulai());
            ps.setString(5, t.getDeadline());
            ps.setString(6, t.getStatus());
            ps.setString(7, t.getPrioritas());

            ps.executeUpdate();
        }
    }

    // Mengubah tugas
    public void update(Tugas t) throws SQLException {
        String sql = "UPDATE tugas SET "
                   + "id_kategori=?, judul=?, deskripsi=?, tanggal_mulai=?, "
                   + "deadline=?, status=?, prioritas=? "
                   + "WHERE id_tugas=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, t.getIdKategori());
            ps.setString(2, t.getJudul());
            ps.setString(3, t.getDeskripsi());
            ps.setString(4, t.getTanggalMulai());
            ps.setString(5, t.getDeadline());
            ps.setString(6, t.getStatus());
            ps.setString(7, t.getPrioritas());
            ps.setInt(8, t.getIdTugas());

            ps.executeUpdate();
        }
    }

    // Menghapus tugas
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM tugas WHERE id_tugas=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Menghitung seluruh tugas
    public int countAll() throws SQLException {
        return count("SELECT COUNT(*) FROM tugas");
    }

    // Menghitung tugas berdasarkan status
    public int countByStatus(String status) throws SQLException {
        String sql = "SELECT COUNT(*) FROM tugas WHERE status=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    // Method untuk menghitung data
    private int count(String sql) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }
}
