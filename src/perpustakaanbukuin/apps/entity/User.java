/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.entity;

import java.util.Objects;

/**
 *
 * @author IchsanN
 */
public class User {
    private Integer uid;
    private Integer role_id;
    private String nama;
    private String email;
    private String password;
    private String tanggal_dibuat;

    public User() {
    }

    public User(int uid, int role_id, String nama, String email, String password, String tanggal_dibuat) {
        this.uid = uid;
        this.role_id = role_id;
        this.nama = nama;
        this.email = email;
        this.password = password;
        this.tanggal_dibuat = tanggal_dibuat;
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public int getRole_id() {
        return role_id;
    }

    public void setRole_id(int role_id) {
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

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 83 * hash + this.uid;
        hash = 83 * hash + this.role_id;
        hash = 83 * hash + Objects.hashCode(this.nama);
        hash = 83 * hash + Objects.hashCode(this.email);
        hash = 83 * hash + Objects.hashCode(this.password);
        hash = 83 * hash + Objects.hashCode(this.tanggal_dibuat);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final User other = (User) obj;
        if (this.uid != other.uid) {
            return false;
        }
        if (this.role_id != other.role_id) {
            return false;
        }
        if (!Objects.equals(this.nama, other.nama)) {
            return false;
        }
        if (!Objects.equals(this.email, other.email)) {
            return false;
        }
        if (!Objects.equals(this.password, other.password)) {
            return false;
        }
        if (!Objects.equals(this.tanggal_dibuat, other.tanggal_dibuat)) {
            return false;
        }
        return true;
    }

}
