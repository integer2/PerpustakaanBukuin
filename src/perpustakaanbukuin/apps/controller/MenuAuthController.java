/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.controller;

import perpustakaanbukuin.apps.view.AuthLoginView;
import perpustakaanbukuin.apps.view.AuthMainView;
import perpustakaanbukuin.apps.view.AuthRegisterView;

/**
 *
 * @author IchsanN
 */
public class MenuAuthController {
    private AuthMainView mainView;
    private AuthRegisterView registerView;
    private AuthLoginView loginView;

    public void setMainView(AuthMainView mainView) {
        this.mainView = mainView;
    }

    public void setRegisterView(AuthRegisterView registerView) {
        this.registerView = registerView;
    }

    public void setLoginView(AuthLoginView loginView) {
        this.loginView = loginView;
    }
    
    public void halamanRegister(AuthMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(registerView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }
    
    public void halamanLogin(AuthMainView mainView) {
        mainView.getMainPanel().removeAll();
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();

        mainView.getMainPanel().add(loginView.getMainPanel());
        mainView.getMainPanel().repaint();
        mainView.getMainPanel().revalidate();
    }
}
