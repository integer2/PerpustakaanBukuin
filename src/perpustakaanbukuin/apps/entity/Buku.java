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
public class Buku {

    private Integer id;
    private String kategoriid;
    private String judul;
    private String penulis;
    private String penerbit;
    private String tahun_terbit;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getKategoriid() {
        return kategoriid;
    }

    public void setKategoriid(String kategoriid) {
        this.kategoriid = kategoriid;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public String getTahun_terbit() {
        return tahun_terbit;
    }

    public void setTahun_terbit(String tahun_terbit) {
        this.tahun_terbit = tahun_terbit;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 41 * hash + Objects.hashCode(this.id);
        hash = 41 * hash + Objects.hashCode(this.kategoriid);
        hash = 41 * hash + Objects.hashCode(this.judul);
        hash = 41 * hash + Objects.hashCode(this.penulis);
        hash = 41 * hash + Objects.hashCode(this.penerbit);
        hash = 41 * hash + Objects.hashCode(this.tahun_terbit);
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
        final Buku other = (Buku) obj;
        if (!Objects.equals(this.kategoriid, other.kategoriid)) {
            return false;
        }
        if (!Objects.equals(this.judul, other.judul)) {
            return false;
        }
        if (!Objects.equals(this.penulis, other.penulis)) {
            return false;
        }
        if (!Objects.equals(this.penerbit, other.penerbit)) {
            return false;
        }
        if (!Objects.equals(this.tahun_terbit, other.tahun_terbit)) {
            return false;
        }
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

}
