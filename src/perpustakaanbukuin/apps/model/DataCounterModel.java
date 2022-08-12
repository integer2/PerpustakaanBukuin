/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.model;

import java.sql.SQLException;
import perpustakaanbukuin.apps.database.BukuinDB;
import perpustakaanbukuin.apps.impl.DataCounterDaoImpl;
import perpustakaanbukuin.apps.service.DataCounterDao;
import perpustakaanbukuin.apps.entity.DataCounter;

/**
 *
 * @author IchsanN
 */
public class DataCounterModel {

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

    public void count() throws SQLException {
        DataCounterDao dao = BukuinDB.getDataCounterDao();
        DataCounter dataCounter = dao.getDataCounter();
        this.total_buku = dataCounter.getTotal_buku();
        this.total_peminjam = dataCounter.getTotal_peminjam();
        this.total_pengguna = dataCounter.getTotal_pengguna();
    }
}
