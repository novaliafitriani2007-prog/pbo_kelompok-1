/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package app;

import javax.swing.SwingUtilities;

import view.DashboardView;
import controller.TugasController;
import controller.KategoriController;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            DashboardView dashboard = new DashboardView();

            TugasController tugasController =
                    new TugasController(dashboard);

            KategoriController kategoriController =
                    new KategoriController(dashboard, tugasController);

            dashboard.setVisible(true);
        });
    }
}
