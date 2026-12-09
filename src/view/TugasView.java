/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TugasView extends JPanel {

    public JTextField txtJudul = new JTextField();
    public JTextArea txtDeskripsi = new JTextArea(3, 20);
    public JTextField txtTanggalMulai = new JTextField("2026-12-03");
    public JTextField txtDeadline = new JTextField("2026-12-10");
    public JTextField txtCari = new JTextField(15);

    // Dropdown kategori untuk form tugas
    public JComboBox<model.Kategori> cmbKategori = new JComboBox<>();

    // Dropdown untuk filter daftar tugas
    public JComboBox<String> cmbFilterKategori = new JComboBox<>();

    public JComboBox<String> cmbStatus = new JComboBox<>(
        new String[]{
            "Belum Dikerjakan",
            "Sedang Dikerjakan",
            "Selesai"
        }
    );

    public JComboBox<String> cmbPrioritas = new JComboBox<>(
        new String[]{"Rendah", "Sedang", "Tinggi"}
    );

    public JButton btnTambah = new JButton("Tambah");
    public JButton btnEdit = new JButton("Ubah");
    public JButton btnHapus = new JButton("Hapus");
    public JButton btnReset = new JButton("Reset");
    public JButton btnCari = new JButton("Cari");

    public JTable tabelTugas;
    public DefaultTableModel modelTabel;

    public TugasView() {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Judul halaman
        JLabel judul = new JLabel("Manajemen Tugas");
        judul.setFont(new Font("Arial", Font.BOLD, 22));

        // Form data
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 5));
        form.setBorder(
            BorderFactory.createTitledBorder("Form Data Tugas")
        );

        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);

        form.add(new JLabel("Judul Tugas"));
        form.add(txtJudul);

        form.add(new JLabel("Kategori"));
        form.add(cmbKategori);

        form.add(new JLabel("Deskripsi"));
        JScrollPane scrollDeskripsi = new JScrollPane(txtDeskripsi);
        scrollDeskripsi.setPreferredSize(new Dimension(200, 55));
        form.add(scrollDeskripsi);

        form.add(new JLabel("Tanggal Mulai (YYYY-MM-DD)"));
        form.add(txtTanggalMulai);

        form.add(new JLabel("Deadline (YYYY-MM-DD)"));
        form.add(txtDeadline);

        form.add(new JLabel("Keterangan"));
        form.add(cmbStatus);

        form.add(new JLabel("Prioritas"));
        form.add(cmbPrioritas);

        // Tombol CRUD
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tombol.add(btnTambah);
        tombol.add(btnEdit);
        tombol.add(btnHapus);
        tombol.add(btnReset);

        // Bagian atas
        JPanel bagianAtas = new JPanel(new BorderLayout(5, 5));
        bagianAtas.add(judul, BorderLayout.NORTH);
        bagianAtas.add(form, BorderLayout.CENTER);
        bagianAtas.add(tombol, BorderLayout.SOUTH);

        // Pencarian dan filter kategori
        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panelCari.add(new JLabel("Cari Judul:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);

        panelCari.add(new JLabel("Filter Kategori:"));

        cmbFilterKategori.addItem("Semua Kategori");
        panelCari.add(cmbFilterKategori);

        // Tabel tugas
        String[] kolom = {
            "ID", "Judul", "Kategori", "Deskripsi",
            "Tanggal Mulai", "Deadline", "Keterangan", "Prioritas"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelTugas = new JTable(modelTabel);
        tabelTugas.setRowHeight(24);
        tabelTugas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Lebar kolom
        tabelTugas.getColumnModel().getColumn(0).setPreferredWidth(45);
        tabelTugas.getColumnModel().getColumn(1).setPreferredWidth(150);
        tabelTugas.getColumnModel().getColumn(2).setPreferredWidth(110);
        tabelTugas.getColumnModel().getColumn(3).setPreferredWidth(180);
        tabelTugas.getColumnModel().getColumn(4).setPreferredWidth(120);
        tabelTugas.getColumnModel().getColumn(5).setPreferredWidth(120);
        tabelTugas.getColumnModel().getColumn(6).setPreferredWidth(140);
        tabelTugas.getColumnModel().getColumn(7).setPreferredWidth(90);

        JScrollPane scrollTabel = new JScrollPane(tabelTugas);

        JPanel bagianBawah = new JPanel(new BorderLayout(5, 5));
        bagianBawah.setBorder(
            BorderFactory.createTitledBorder("Daftar Tugas")
        );

        bagianBawah.add(panelCari, BorderLayout.NORTH);
        bagianBawah.add(scrollTabel, BorderLayout.CENTER);

        // Membagi ruang form dan tabel
        JSplitPane pembagi = new JSplitPane(
            JSplitPane.VERTICAL_SPLIT,
            bagianAtas,
            bagianBawah
        );

        pembagi.setResizeWeight(0.58);
        pembagi.setDividerLocation(0.58);
        pembagi.setContinuousLayout(true);

        add(pembagi, BorderLayout.CENTER);
    }

    public JTextField getTxtJudul() {
        return txtJudul;
    }

    public JTextArea getTxtDeskripsi() {
        return txtDeskripsi;
    }

    public JTextField getTxtTanggalMulai() {
        return txtTanggalMulai;
    }

    public JTextField getTxtDeadline() {
        return txtDeadline;
    }

    public JTextField getTxtCari() {
        return txtCari;
    }

    public JComboBox<model.Kategori> getCmbKategori() {
        return cmbKategori;
    }

    public JComboBox<String> getCmbFilterKategori() {
        return cmbFilterKategori;
    }

    public JComboBox<String> getCmbStatus() {
        return cmbStatus;
    }

    public JComboBox<String> getCmbPrioritas() {
        return cmbPrioritas;
    }

    public JButton getBtnTambah() {
        return btnTambah;
    }

    public JButton getBtnEdit() {
        return btnEdit;
    }

    public JButton getBtnHapus() {
        return btnHapus;
    }

    public JButton getBtnReset() {
        return btnReset;
    }

    public JButton getBtnCari() {
        return btnCari;
    }

    public JTable getTabelTugas() {
        return tabelTugas;
    }

    public DefaultTableModel getModelTabel() {
        return modelTabel;
    }
}
