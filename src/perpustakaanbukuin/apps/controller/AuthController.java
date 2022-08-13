/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.controller;

import java.sql.SQLException;

import javax.swing.JOptionPane;

import perpustakaanbukuin.apps.database.BukuinDB;
import perpustakaanbukuin.apps.entity.User;
import perpustakaanbukuin.apps.exception.BukuException;
import perpustakaanbukuin.apps.exception.KategoriBukuException;
import perpustakaanbukuin.apps.exception.PeminjamanException;
import perpustakaanbukuin.apps.exception.UserException;
import perpustakaanbukuin.apps.model.UserModel;
import perpustakaanbukuin.apps.service.UserDao;
import perpustakaanbukuin.apps.view.AdminMainView;
import perpustakaanbukuin.apps.view.AuthLoginView;
import perpustakaanbukuin.apps.view.AuthMainView;
import perpustakaanbukuin.apps.view.AuthRegisterView;
import perpustakaanbukuin.apps.view.CustomerMainView;

/**
 *
 * @author IchsanN
 */
public class AuthController {

    private UserModel userModel;
    private AuthMainView authMainView;

    public void setUserModel(UserModel userModel) {
        this.userModel = userModel;
    }

    public UserModel getUserModel() {
        return userModel;
    }

    public void setMainView(AuthMainView mainView) {
        this.authMainView = mainView;
    }

    public void login(AuthLoginView loginView) throws UserException, SQLException, KategoriBukuException, BukuException, PeminjamanException {
        String email = loginView.getInputEmail().getText();
        String password = loginView.getInputPassword().getText();
        // validasi email dan password
        if (email.isEmpty()) {
            throw new UserException("Email harus diisi");
        }
        if (!email.contains("@")) {
            throw new UserException("Email tidak valid");
        }
        if (password.isEmpty()) {
            throw new UserException("Password harus diisi");
        }
        userModel.setEmail(email);
        userModel.setPassword(password);
        try {
            userModel.login();
            if (null == userModel.getRole_id()) {
                throw new UserException("Role tidak ditemukan");
            } else {
                switch (userModel.getRole_id()) {
                    case 2:
                        AdminMainView adminMainView = new AdminMainView(this);
                        adminMainView.setVisible(true);
                        authMainView.dispose();
                        break;
                    case 3:
                        CustomerMainView customerMainView = new CustomerMainView(this);
                        customerMainView.setVisible(true);
                        authMainView.dispose();
                        break;
                    default:
                        throw new UserException("Role tidak ditemukan");
                }
            }
        } catch (SQLException | UserException e) {
            throw new UserException(e.getMessage());
        }
    }

    public void register(AuthRegisterView registerView) throws UserException, SQLException {
        String nama = registerView.getInputNama().getText();
        String email = registerView.getInputEmail().getText();
        String password = registerView.getInputPassword().getText();
        String confirmPassword = registerView.getInputConfirmPassword().getText();
        if (nama.isEmpty()) {
            throw new UserException("Nama harus diisi");
        }
        if (email.isEmpty()) {
            throw new UserException("Email harus diisi");
        }
        if (!email.contains("@")) {
            throw new UserException("Email tidak valid");
        }
        if (password.isEmpty()) {
            throw new UserException("Password harus diisi");
        }
        if (confirmPassword.isEmpty()) {
            throw new UserException("Konfirmasi password harus diisi");
        }
        if (!password.equals(confirmPassword)) {
            throw new UserException("Password dan konfirmasi password tidak sama");
        }
        userModel.setRole_id(3);
        userModel.setNama(nama);
        userModel.setEmail(email);
        userModel.setPassword(password);
        try {
            userModel.register();
            JOptionPane.showMessageDialog(authMainView, "Pendaftaran berhasil");
        } catch (SQLException | UserException e) {
            System.out.println(e.getMessage());
            throw new UserException(e.getMessage());
        }
    }

    public void logoutAdmin(AdminMainView mainView) {
        mainView.dispose();
        userModel.logout();
        new AuthMainView();
    }

    public void logouUser(CustomerMainView mainView) {
        mainView.dispose();
        userModel.logout();
        new AuthMainView();
    }
}
