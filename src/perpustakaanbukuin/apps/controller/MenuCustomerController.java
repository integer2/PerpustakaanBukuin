/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.controller;

import perpustakaanbukuin.apps.view.AboutView;
import perpustakaanbukuin.apps.view.AkunView;
import perpustakaanbukuin.apps.view.CustomerKatalogBukuView;
import perpustakaanbukuin.apps.view.CustomerMainView;
import perpustakaanbukuin.apps.view.CustomerPustakaSayaView;

/**
 *
 * @author IchsanN
 */
public class MenuCustomerController {

    private CustomerMainView mainView;
    private CustomerKatalogBukuView katalogBukuView;
    private CustomerPustakaSayaView pustakaSayaView;
    private AkunView akunView;
    private AboutView aboutView;

    public void setMainView(CustomerMainView mainView) {
        this.mainView = mainView;
    }

    public void setKatalogBukuView(CustomerKatalogBukuView katalogBukuView) {
        this.katalogBukuView = katalogBukuView;
    }

    public void setPustakaSayaView(CustomerPustakaSayaView pustakaSayaView) {
        this.pustakaSayaView = pustakaSayaView;
    }

    public void setAkunView(AkunView akunView) {
        this.akunView = akunView;
    }

    public void setAboutView(AboutView aboutView) {
        this.aboutView = aboutView;
    }

    public void halamanKatalogBuku(CustomerMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(katalogBukuView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamanPustakaSaya(CustomerMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(pustakaSayaView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamanAkun(CustomerMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(akunView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }

    public void halamanAbout(CustomerMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(aboutView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }
}
