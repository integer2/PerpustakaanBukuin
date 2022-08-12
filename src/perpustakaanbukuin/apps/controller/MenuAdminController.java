/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.controller;

import perpustakaanbukuin.apps.view.AdminDashboardView;
import perpustakaanbukuin.apps.view.AdminKelolaBukuView;
import perpustakaanbukuin.apps.view.AdminMainView;
import perpustakaanbukuin.apps.view.AdminPeminjamanView;
import perpustakaanbukuin.apps.view.AdminPenggunaView;

/**
 *
 * @author IchsanN
 */
public class MenuAdminController {

    private AdminMainView mainView;
    private AdminDashboardView dashboardView;
    private AdminKelolaBukuView kelolaBukuView;
    private AdminPeminjamanView peminjamanView;
    private AdminPenggunaView penggunaView;

    public void setMainView(AdminMainView mainView) {
        this.mainView = mainView;
    }

    public void setDashboardView(AdminDashboardView dashboardView) {
        this.dashboardView = dashboardView;
    }

    public void setKelolaBukuView(AdminKelolaBukuView kelolaBukuView) {
        this.kelolaBukuView = kelolaBukuView;
    }

    public void setPeminjamanView(AdminPeminjamanView peminjamanView) {
        this.peminjamanView = peminjamanView;
    }

    public void setPenggunaView(AdminPenggunaView penggunaView) {
        this.penggunaView = penggunaView;
    }

    public void halamanDashboard(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(dashboardView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamanKelolaBuku(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(kelolaBukuView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamanPeminjamanView(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(peminjamanView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamanPenggunaView(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(penggunaView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }
}
