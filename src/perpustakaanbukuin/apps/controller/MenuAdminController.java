/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.controller;

import perpustakaanbukuin.apps.view.AboutView;
import perpustakaanbukuin.apps.view.AdminDashboardView;
import perpustakaanbukuin.apps.view.AdminKelolaBukuView;
import perpustakaanbukuin.apps.view.AdminMainView;
import perpustakaanbukuin.apps.view.AdminPeminjamanView;
import perpustakaanbukuin.apps.view.AdminPenggunaView;
import perpustakaanbukuin.apps.view.AkunView;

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
    private AkunView akunView;
    private AboutView aboutView;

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

    public void setAkunView(AkunView akunView) {
        this.akunView = akunView;
    }

    public void setAboutView(AboutView aboutView) {
        this.aboutView = aboutView;
    }

    public void halamanDashboard(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(dashboardView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamaKelolaBuku(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(kelolaBukuView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamanPeminjaman(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(peminjamanView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamanPengguna(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(penggunaView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamanAkun(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(akunView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }
    
    public void halamanAbout(AdminMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(aboutView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }
}
