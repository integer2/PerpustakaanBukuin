/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.controller;

import java.sql.SQLException;
import java.util.List;
import perpustakaanbukuin.apps.model.PeminjamanModel;
import perpustakaanbukuin.apps.entity.Buku;
import perpustakaanbukuin.apps.exception.PeminjamanException;

/**
 *
 * @author IchsanN
 */
public class PeminjamanController {
    PeminjamanModel peminjamanModel;

    public void setPeminjamanModel(PeminjamanModel peminjamanModel) {
        this.peminjamanModel = peminjamanModel;
    }
    
    public void pinjamBuku(List<Buku> listBuku, Integer uid) throws PeminjamanException, SQLException {
        peminjamanModel.setListBuku(listBuku);
        peminjamanModel.setUid(uid);
        peminjamanModel.pinjamBuku();
    }
}
