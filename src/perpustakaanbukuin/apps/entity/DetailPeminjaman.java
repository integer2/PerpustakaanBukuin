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
public class DetailPeminjaman {

    private Integer no_peminjaman;
    private String nama_peminjam;
    private String judul;
    private String tgl_peminjaman;
    private String tgl_kembali;

    public Integer getNo_peminjaman() {
        return no_peminjaman;
    }

    public void setNo_peminjaman(Integer no_peminjaman) {
        this.no_peminjaman = no_peminjaman;
    }

    public String getNama_peminjam() {
        return nama_peminjam;
    }

    public void setNama_peminjam(String nama_peminjam) {
        this.nama_peminjam = nama_peminjam;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getTgl_peminjaman() {
        return tgl_peminjaman;
    }

    public void setTgl_peminjaman(String tgl_peminjaman) {
        this.tgl_peminjaman = tgl_peminjaman;
    }

    public String getTgl_kembali() {
        return tgl_kembali;
    }

    public void setTgl_kembali(String tgl_kembali) {
        this.tgl_kembali = tgl_kembali;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 29 * hash + Objects.hashCode(this.no_peminjaman);
        hash = 29 * hash + Objects.hashCode(this.nama_peminjam);
        hash = 29 * hash + Objects.hashCode(this.judul);
        hash = 29 * hash + Objects.hashCode(this.tgl_peminjaman);
        hash = 29 * hash + Objects.hashCode(this.tgl_kembali);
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
        final DetailPeminjaman other = (DetailPeminjaman) obj;
        if (!Objects.equals(this.nama_peminjam, other.nama_peminjam)) {
            return false;
        }
        if (!Objects.equals(this.judul, other.judul)) {
            return false;
        }
        if (!Objects.equals(this.tgl_peminjaman, other.tgl_peminjaman)) {
            return false;
        }
        if (!Objects.equals(this.tgl_kembali, other.tgl_kembali)) {
            return false;
        }
        if (!Objects.equals(this.no_peminjaman, other.no_peminjaman)) {
            return false;
        }
        return true;
    }

}
