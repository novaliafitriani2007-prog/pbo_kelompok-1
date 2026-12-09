/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package controller;

import model.Tugas;
import model.TugasModel;
import model.Kategori;
import model.KategoriModel;
import view.DashboardView;
import view.TugasView;

import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TugasController {

    private DashboardView dashboard;
    private TugasView view;
    private TugasModel model;
    private KategoriModel kategoriModel;

    private int idTerpilih = -1;

    public TugasController(DashboardView dashboard) {

        this.dashboard = dashboard;
        this.view = dashboard.getTugasView();
        this.model = new TugasModel();
        this.kategoriModel = new KategoriModel();

        loadKategori();
        initEvent();
        loadTugas();
    }

    private void initEvent() {

        view.getBtnTambah().addActionListener(e -> tambah());
        view.getBtnEdit().addActionListener(e -> edit());
        view.getBtnHapus().addActionListener(e -> hapus());
        view.getBtnReset().addActionListener(e -> reset());
        view.getBtnCari().addActionListener(e -> loadTugas());

        // Filter otomatis ketika kategori dipilih
        view.getCmbFilterKategori().addActionListener(e -> {
            idTerpilih = -1;
            view.getTabelTugas().clearSelection();
            loadTugas();
        });

        // Memilih data dari tabel
        view.getTabelTugas().getSelectionModel()
            .addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    pilihData();
                }
            });
    }

    public void loadKategori() {

        try {
            // Memuat kategori untuk form tambah tugas
            JComboBox<Kategori> combo = view.getCmbKategori();
            combo.removeAllItems();

            // Memuat kategori untuk filter
            JComboBox<String> filter = view.getCmbFilterKategori();
            filter.removeAllItems();
            filter.addItem("Semua Kategori");

            ArrayList<Kategori> daftar = kategoriModel.getAll();

            for (Kategori k : daftar) {
                combo.addItem(k);
                filter.addItem(k.getNamaKategori());
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view,
                "Gagal memuat kategori: " + e.getMessage()
            );
        }
    }

    private void loadTugas() {

        try {
            String keyword = view.getTxtCari().getText().trim();

            // Mengambil tugas berdasarkan pencarian judul
            ArrayList<Tugas> daftar = model.getAll(keyword);

            // Mengambil pilihan filter kategori
            String kategoriDipilih =
                (String) view.getCmbFilterKategori().getSelectedItem();

            view.getModelTabel().setRowCount(0);

            for (Tugas t : daftar) {

                // Jika memilih kategori tertentu, tampilkan kategori tersebut saja
                if (kategoriDipilih != null
                    && !kategoriDipilih.equals("Semua Kategori")
                    && !kategoriDipilih.equals(t.getNamaKategori())) {

                    continue;
                }

                view.getModelTabel().addRow(new Object[]{
                    t.getIdTugas(),
                    t.getJudul(),
                    t.getNamaKategori(),
                    t.getDeskripsi(),
                    t.getTanggalMulai(),
                    t.getDeadline(),
                    t.getStatus(),
                    t.getPrioritas()
                });
            }

            updateDashboard();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view,
                "Gagal memuat tugas: " + e.getMessage()
            );
        }
    }

    private void tambah() {

        if (!validasi()) {
            return;
        }

        try {
            Kategori kategori =
                (Kategori) view.getCmbKategori().getSelectedItem();

            Tugas t = ambilDataForm();

            t.setIdKategori(kategori.getIdKategori());

            model.insert(t);

            JOptionPane.showMessageDialog(
                view,
                "Tugas berhasil ditambahkan!"
            );

            loadTugas();
            reset();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view,
                "Gagal menambahkan tugas: " + e.getMessage()
            );
        }
    }

    private void edit() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(
                view,
                "Pilih tugas yang ingin diedit!"
            );
            return;
        }

        if (!validasi()) {
            return;
        }

        try {
            Kategori kategori =
                (Kategori) view.getCmbKategori().getSelectedItem();

            Tugas t = ambilDataForm();

            t.setIdTugas(idTerpilih);
            t.setIdKategori(kategori.getIdKategori());

            model.update(t);

            JOptionPane.showMessageDialog(
                view,
                "Tugas berhasil diperbarui!"
            );

            loadTugas();
            reset();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view,
                "Gagal mengedit tugas: " + e.getMessage()
            );
        }
    }

    private void hapus() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(
                view,
                "Pilih tugas yang ingin dihapus!"
            );
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            view,
            "Yakin ingin menghapus tugas ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            try {
                model.delete(idTerpilih);

                JOptionPane.showMessageDialog(
                    view,
                    "Tugas berhasil dihapus!"
                );

                loadTugas();
                reset();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    view,
                    "Gagal menghapus tugas: " + e.getMessage()
                );
            }
        }
    }

    private Tugas ambilDataForm() {

        Tugas t = new Tugas();

        t.setJudul(view.getTxtJudul().getText().trim());
        t.setDeskripsi(view.getTxtDeskripsi().getText().trim());
        t.setTanggalMulai(view.getTxtTanggalMulai().getText().trim());
        t.setDeadline(view.getTxtDeadline().getText().trim());
        t.setStatus((String) view.getCmbStatus().getSelectedItem());
        t.setPrioritas((String) view.getCmbPrioritas().getSelectedItem());

        return t;
    }

    private boolean validasi() {

        if (view.getTxtJudul().getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                view,
                "Judul tugas wajib diisi!"
            );
            return false;
        }

        if (view.getCmbKategori().getSelectedItem() == null) {
            JOptionPane.showMessageDialog(
                view,
                "Silakan pilih kategori!"
            );
            return false;
        }

        try {
            LocalDate mulai = LocalDate.parse(
                view.getTxtTanggalMulai().getText().trim()
            );

            LocalDate deadline = LocalDate.parse(
                view.getTxtDeadline().getText().trim()
            );

            if (deadline.isBefore(mulai)) {
                JOptionPane.showMessageDialog(
                    view,
                    "Deadline tidak boleh sebelum tanggal mulai!"
                );
                return false;
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view,
                "Format tanggal harus YYYY-MM-DD.\nContoh: 2026-12-03"
            );
            return false;
        }

        return true;
    }

    private void pilihData() {

        int baris = view.getTabelTugas().getSelectedRow();

        if (baris == -1) {
            return;
        }

        try {
            idTerpilih = Integer.parseInt(
                view.getModelTabel().getValueAt(baris, 0).toString()
            );

            view.getTxtJudul().setText(
                view.getModelTabel().getValueAt(baris, 1).toString()
            );

            view.getTxtDeskripsi().setText(
                view.getModelTabel().getValueAt(baris, 3).toString()
            );

            Object tanggalMulai =
                view.getModelTabel().getValueAt(baris, 4);

            Object deadline =
                view.getModelTabel().getValueAt(baris, 5);

            view.getTxtTanggalMulai().setText(
                tanggalMulai == null ? "" : tanggalMulai.toString()
            );

            view.getTxtDeadline().setText(
                deadline == null ? "" : deadline.toString()
            );

            view.getCmbStatus().setSelectedItem(
                view.getModelTabel().getValueAt(baris, 6).toString()
            );

            view.getCmbPrioritas().setSelectedItem(
                view.getModelTabel().getValueAt(baris, 7).toString()
            );

            String namaKategori =
                view.getModelTabel().getValueAt(baris, 2).toString();

            for (int i = 0;
                 i < view.getCmbKategori().getItemCount(); i++) {

                Kategori k = view.getCmbKategori().getItemAt(i);

                if (k.getNamaKategori().equals(namaKategori)) {
                    view.getCmbKategori().setSelectedIndex(i);
                    break;
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view,
                "Gagal memilih data: " + e.getMessage()
            );
        }
    }

    private void reset() {

        idTerpilih = -1;

        view.getTxtJudul().setText("");
        view.getTxtDeskripsi().setText("");
        view.getTxtTanggalMulai().setText("");
        view.getTxtDeadline().setText("");

        if (view.getCmbKategori().getItemCount() > 0) {
            view.getCmbKategori().setSelectedIndex(0);
        }

        view.getCmbStatus().setSelectedIndex(0);
        view.getCmbPrioritas().setSelectedIndex(1);

        view.getTabelTugas().clearSelection();
    }

    private void updateDashboard() {

        try {
            int total = model.countAll();
            int belum = model.countByStatus("Belum Dikerjakan");
            int proses = model.countByStatus("Sedang Dikerjakan");
            int selesai = model.countByStatus("Selesai");

            dashboard.updateStats(total, belum, proses, selesai);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view,
                "Gagal memperbarui dashboard: " + e.getMessage()
            );
        }
    }
}
