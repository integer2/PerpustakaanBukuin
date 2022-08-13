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
public class Peminjaman {
    private Integer no_peminjaman;
    private Integer uid;
    private String tanggal_peminjaman;
    private String tanggal_berakhir;
    private String status;

    public Integer getNo_peminjaman() {
        return no_peminjaman;
    }

    public void setNo_peminjaman(Integer no_peminjaman) {
        this.no_peminjaman = no_peminjaman;
    }

    public Integer getUid() {
        return uid;
    }

    public void setUid(Integer uid) {
        this.uid = uid;
    }

    public String getTanggal_peminjaman() {
        return tanggal_peminjaman;
    }

    public void setTanggal_peminjaman(String tanggal_peminjaman) {
        this.tanggal_peminjaman = tanggal_peminjaman;
    }

    public String getTanggal_berakhir() {
        return tanggal_berakhir;
    }

    public void setTanggal_berakhir(String tanggal_berakhir) {
        this.tanggal_berakhir = tanggal_berakhir;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + Objects.hashCode(this.no_peminjaman);
        hash = 97 * hash + Objects.hashCode(this.uid);
        hash = 97 * hash + Objects.hashCode(this.tanggal_peminjaman);
        hash = 97 * hash + Objects.hashCode(this.tanggal_berakhir);
        hash = 97 * hash + Objects.hashCode(this.status);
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
        final Peminjaman other = (Peminjaman) obj;
        if (!Objects.equals(this.tanggal_peminjaman, other.tanggal_peminjaman)) {
            return false;
        }
        if (!Objects.equals(this.tanggal_berakhir, other.tanggal_berakhir)) {
            return false;
        }
        if (!Objects.equals(this.status, other.status)) {
            return false;
        }
        if (!Objects.equals(this.no_peminjaman, other.no_peminjaman)) {
            return false;
        }
        if (!Objects.equals(this.uid, other.uid)) {
            return false;
        }
        return true;
    }
    
    
}
