/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package view;

import javax.swing.*;
import java.awt.*;

public class DashboardView extends JFrame {

    private TugasView tugasView;
    private KategoriView kategoriView;

    private JLabel lblTotalTugas;
    private JLabel lblBelum;
    private JLabel lblProses;
    private JLabel lblSelesai;

    public DashboardView() {

        setTitle("Sistem Manajemen Tugas");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tugasView = new TugasView();
        kategoriView = new KategoriView();

        // Tab utama
        JTabbedPane tabUtama = new JTabbedPane();

        tabUtama.addTab("Dashboard", buatDashboard());

        // Tab di dalam Manajemen Tugas
        JTabbedPane tabManajemen = new JTabbedPane();

        tabManajemen.addTab("Data Tugas", tugasView);
        tabManajemen.addTab("Kategori", kategoriView);

        tabUtama.addTab("Manajemen Tugas", tabManajemen);

        add(tabUtama, BorderLayout.CENTER);
    }

    private JPanel buatDashboard() {

        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JLabel judul = new JLabel(
            "Dashboard Sistem Manajemen Tugas"
        );
        judul.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel deskripsi = new JLabel(
            "Kelola tugas dan kategori dengan lebih mudah."
        );

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.add(judul);
        header.add(deskripsi);

        JPanel kartu = new JPanel(new GridLayout(1, 4, 15, 15));

        lblTotalTugas = new JLabel("0");
        lblBelum = new JLabel("0");
        lblProses = new JLabel("0");
        lblSelesai = new JLabel("0");

        kartu.add(buatKartu("Total Tugas", lblTotalTugas));
        kartu.add(buatKartu("Belum Dikerjakan", lblBelum));
        kartu.add(buatKartu("Sedang Dikerjakan", lblProses));
        kartu.add(buatKartu("Selesai", lblSelesai));

        JPanel isi = new JPanel(new BorderLayout(10, 20));
        isi.add(header, BorderLayout.NORTH);
        isi.add(kartu, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "Sistem Manajemen Tugas - Aplikasi Desktop Java"
        );
        footer.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(isi, BorderLayout.NORTH);
        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel buatKartu(String nama, JLabel angka) {

        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 5));

        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        angka.setFont(new Font("Arial", Font.BOLD, 30));
        angka.setForeground(new Color(35, 90, 170));

        JLabel label = new JLabel(nama);
        label.setFont(new Font("Arial", Font.PLAIN, 13));

        panel.add(label);
        panel.add(angka);

        return panel;
    }

    public TugasView getTugasView() {
        return tugasView;
    }

    public KategoriView getKategoriView() {
        return kategoriView;
    }

    public void updateStats(
        int total, int belum, int proses, int selesai
    ) {
        lblTotalTugas.setText(String.valueOf(total));
        lblBelum.setText(String.valueOf(belum));
        lblProses.setText(String.valueOf(proses));
        lblSelesai.setText(String.valueOf(selesai));
    }
}
