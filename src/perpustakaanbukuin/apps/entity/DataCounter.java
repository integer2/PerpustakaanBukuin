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
public class DataCounter {

    private Integer total_buku;
    private Integer total_peminjam;
    private Integer total_pengguna;

    public Integer getTotal_buku() {
        return total_buku;
    }

    public void setTotal_buku(Integer total_buku) {
        this.total_buku = total_buku;
    }

    public Integer getTotal_peminjam() {
        return total_peminjam;
    }

    public void setTotal_peminjam(Integer total_peminjam) {
        this.total_peminjam = total_peminjam;
    }

    public Integer getTotal_pengguna() {
        return total_pengguna;
    }

    public void setTotal_pengguna(Integer total_pengguna) {
        this.total_pengguna = total_pengguna;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 13 * hash + Objects.hashCode(this.total_buku);
        hash = 13 * hash + Objects.hashCode(this.total_peminjam);
        hash = 13 * hash + Objects.hashCode(this.total_pengguna);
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
        final DataCounter other = (DataCounter) obj;
        if (!Objects.equals(this.total_buku, other.total_buku)) {
            return false;
        }
        if (!Objects.equals(this.total_peminjam, other.total_peminjam)) {
            return false;
        }
        if (!Objects.equals(this.total_pengguna, other.total_pengguna)) {
            return false;
        }
        return true;
    }
}
