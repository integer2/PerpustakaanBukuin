/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.model;

import java.sql.SQLException;
import perpustakaanbukuin.apps.database.BukuinDB;
import perpustakaanbukuin.apps.entity.User;
import perpustakaanbukuin.apps.exception.UserException;
import perpustakaanbukuin.apps.service.UserDao;

/**
 *
 * @author IchsanN
 */
public class UserModel {
    
    private Integer uid;
    private Integer role_id;
    private String nama;
    private String email;
    private String password;
    private String tanggal_dibuat;
    
    public Integer getUid() {
        return uid;
    }
    
    public void setUid(Integer uid) {
        this.uid = uid;
    }
    
    public Integer getRole_id() {
        return role_id;
    }
    
    public void setRole_id(Integer role_id) {
        this.role_id = role_id;
    }
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getTanggal_dibuat() {
        return tanggal_dibuat;
    }
    
    public void setTanggal_dibuat(String tanggal_dibuat) {
        this.tanggal_dibuat = tanggal_dibuat;
    }
    
    public void login() throws UserException, SQLException {
        UserDao dao = BukuinDB.getUserDao();
        User user = dao.getUserByEmailPassword(this.email, this.password);
        if (user == null) {
            throw new UserException("Email atau password salah");
        }
        this.uid = user.getUid();
        this.role_id = user.getRole_id();
        this.nama = user.getNama();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.tanggal_dibuat = user.getTanggal_dibuat();
    }
    
    public void register() throws UserException, SQLException {
        UserDao dao = BukuinDB.getUserDao();
        User user = new User();
        user.setRole_id(role_id);
        user.setNama(nama);
        user.setEmail(email);
        user.setPassword(password);
        dao.insertUser(user);
    }
    
    public void update() throws UserException, SQLException {
        UserDao dao = BukuinDB.getUserDao();
        User user = new User();
        user.setUid(uid);
        user.setNama(nama);
        user.setPassword(password);
        user.setEmail(email);
        dao.updateUser(user);
    }
    
    public void logout() {
        this.setUid(null);
        this.setRole_id(null);
        this.setNama(null);
        this.setEmail(null);
        this.setPassword(null);
        this.setTanggal_dibuat(null);
    }
    
}
