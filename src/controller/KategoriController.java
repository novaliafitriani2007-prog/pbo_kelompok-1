/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;

import model.Kategori;
import model.KategoriModel;
import view.DashboardView;
import view.KategoriView;

import javax.swing.*;
import java.util.ArrayList;

public class KategoriController {

    private KategoriView view;
    private KategoriModel model;
    private TugasController tugasController;

    private int idTerpilih = -1;

    public KategoriController(
        DashboardView dashboard,
        TugasController tugasController
    ) {

        this.view = dashboard.getKategoriView();
        this.model = new KategoriModel();
        this.tugasController = tugasController;

        initEvent();
        loadKategori();
    }

    private void initEvent() {

        view.getBtnTambah().addActionListener(e -> tambah());
        view.getBtnEdit().addActionListener(e -> edit());
        view.getBtnHapus().addActionListener(e -> hapus());
        view.getBtnReset().addActionListener(e -> reset());

        view.getTabelKategori().getSelectionModel()
            .addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    pilihData();
                }
            });
    }

    private void loadKategori() {

        try {
            ArrayList<Kategori> daftar = model.getAll();

            view.getModelTabel().setRowCount(0);

            for (Kategori k : daftar) {
                view.getModelTabel().addRow(new Object[]{
                    k.getIdKategori(),
                    k.getNamaKategori(),
                    k.getDeskripsi()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view, "Gagal memuat kategori: " + e.getMessage()
            );
        }
    }

    private void tambah() {

        String nama = view.getTxtNama().getText().trim();
        String deskripsi = view.getTxtDeskripsi().getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Nama kategori wajib diisi!");
            return;
        }

        try {
            Kategori k = new Kategori(0, nama, deskripsi);

            model.insert(k);

            JOptionPane.showMessageDialog(view, "Kategori berhasil ditambahkan!");

            setelahPerubahan();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view, "Gagal menambahkan kategori: " + e.getMessage()
            );
        }
    }

    private void edit() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(view, "Pilih kategori yang ingin diedit!");
            return;
        }

        String nama = view.getTxtNama().getText().trim();
        String deskripsi = view.getTxtDeskripsi().getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Nama kategori wajib diisi!");
            return;
        }

        try {
            Kategori k = new Kategori(idTerpilih, nama, deskripsi);

            model.update(k);

            JOptionPane.showMessageDialog(view, "Kategori berhasil diperbarui!");

            setelahPerubahan();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                view, "Gagal mengedit kategori: " + e.getMessage()
            );
        }
    }

    private void hapus() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(view, "Pilih kategori yang ingin dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
            view,
            "Yakin ingin menghapus kategori ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            try {
                model.delete(idTerpilih);

                JOptionPane.showMessageDialog(view, "Kategori berhasil dihapus!");

                setelahPerubahan();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                    view,
                    "Kategori tidak dapat dihapus. "
                    + "Mungkin masih digunakan oleh data tugas.\n"
                    + e.getMessage()
                );
            }
        }
    }

    private void pilihData() {

        int baris = view.getTabelKategori().getSelectedRow();

        if (baris == -1) {
            return;
        }

        idTerpilih = Integer.parseInt(
            view.getModelTabel().getValueAt(baris, 0).toString()
        );

        view.getTxtNama().setText(
            view.getModelTabel().getValueAt(baris, 1).toString()
        );

        Object deskripsi = view.getModelTabel().getValueAt(baris, 2);

        view.getTxtDeskripsi().setText(
            deskripsi == null ? "" : deskripsi.toString()
        );
    }

    private void reset() {

        idTerpilih = -1;

        view.getTxtNama().setText("");
        view.getTxtDeskripsi().setText("");

        view.getTabelKategori().clearSelection();
    }

    private void setelahPerubahan() {

        loadKategori();
        reset();

        // Perbarui pilihan kategori pada form tugas
        tugasController.loadKategori();
    }
}

