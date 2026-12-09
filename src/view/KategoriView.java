/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KategoriView extends JPanel {

    public JTextField txtNama = new JTextField();
    public JTextArea txtDeskripsi = new JTextArea(4, 20);

    public JButton btnTambah = new JButton("Tambah");
    public JButton btnEdit = new JButton("Edit");
    public JButton btnHapus = new JButton("Hapus");
    public JButton btnReset = new JButton("Reset");

    public JTable tabelKategori;
    public DefaultTableModel modelTabel;

    public KategoriView() {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel judul = new JLabel("Manajemen Kategori");
        judul.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel panelForm = new JPanel(new GridLayout(0, 2, 10, 10));
        panelForm.setBorder(
            BorderFactory.createTitledBorder("Form Data Kategori")
        );

        panelForm.add(new JLabel("Nama Kategori"));
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Deskripsi"));
        panelForm.add(new JScrollPane(txtDeskripsi));

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTombol.add(btnTambah);
        panelTombol.add(btnEdit);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        JPanel bagianAtas = new JPanel(new BorderLayout(10, 10));
        bagianAtas.add(judul, BorderLayout.NORTH);
        bagianAtas.add(panelForm, BorderLayout.CENTER);
        bagianAtas.add(panelTombol, BorderLayout.SOUTH);

        String[] kolom = {
            "ID Kategori",
            "Nama Kategori",
            "Deskripsi"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelKategori = new JTable(modelTabel);
        tabelKategori.setRowHeight(25);

        add(bagianAtas, BorderLayout.NORTH);
        add(new JScrollPane(tabelKategori), BorderLayout.CENTER);
    }

    public JTextField getTxtNama() {
        return txtNama;
    }

    public JTextArea getTxtDeskripsi() {
        return txtDeskripsi;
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

    public JTable getTabelKategori() {
        return tabelKategori;
    }

    public DefaultTableModel getModelTabel() {
        return modelTabel;
    }
}

