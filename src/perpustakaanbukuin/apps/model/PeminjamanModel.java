/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.model;

import java.sql.SQLException;
import java.util.List;
import perpustakaanbukuin.apps.database.BukuinDB;
import perpustakaanbukuin.apps.entity.Buku;
import perpustakaanbukuin.apps.exception.PeminjamanException;
import perpustakaanbukuin.apps.service.PeminjamanDao;

/**
 *
 * @author IchsanN
 */
public class PeminjamanModel {

    private List<Buku> listBuku;
    private Integer uid;

    public List<Buku> getListBuku() {
        return listBuku;
    }

    public void setListBuku(List<Buku> listBuku) {
        this.listBuku = listBuku;
    }

    public Integer getUid() {
        return uid;
    }

    public void setUid(Integer uid) {
        this.uid = uid;
    }

    public void pinjamBuku() throws PeminjamanException, SQLException {
        PeminjamanDao dao = BukuinDB.getPeminjamanDao();
        dao.pinjamBuku(listBuku, uid);
    }

    public void kembalikanBuku() {

    }
}
