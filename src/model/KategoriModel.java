/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package model;

import config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;

public class KategoriModel {

    // Menampilkan seluruh kategori berdasarkan ID terkecil
    public ArrayList<Kategori> getAll() throws SQLException {
        ArrayList<Kategori> daftar = new ArrayList<>();

        String sql = "SELECT * FROM kategori ORDER BY id_kategori ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Kategori k = new Kategori(
                    rs.getInt("id_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getString("deskripsi")
                );

                daftar.add(k);
            }
        }

        return daftar;
    }

    // Menambahkan kategori
    public void insert(Kategori kategori) throws SQLException {
        String sql = "INSERT INTO kategori (nama_kategori, deskripsi) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());
            ps.setString(2, kategori.getDeskripsi());

            ps.executeUpdate();
        }
    }

    // Mengubah kategori
    public void update(Kategori kategori) throws SQLException {
        String sql = "UPDATE kategori SET nama_kategori=?, deskripsi=? WHERE id_kategori=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());
            ps.setString(2, kategori.getDeskripsi());
            ps.setInt(3, kategori.getIdKategori());

            ps.executeUpdate();
        }
    }

    // Menghapus kategori
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM kategori WHERE id_kategori=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
