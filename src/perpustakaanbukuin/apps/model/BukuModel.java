/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.model;

import java.sql.SQLException;
import perpustakaanbukuin.apps.database.BukuinDB;
import perpustakaanbukuin.apps.entity.Buku;
import perpustakaanbukuin.apps.event.BukuListener;
import perpustakaanbukuin.apps.exception.BukuException;
import perpustakaanbukuin.apps.service.BukuDao;

/**
 *
 * @author IchsanN
 */
public class BukuModel {
  private Integer id = 0;
  private String kategoriid = "";
  private String judul = "";
  private String penulis = "";
  private String penerbit = "";
  private String tahun_terbit = "";

  private BukuListener listener;

  public BukuListener getListener() {
    return listener;
  }

  public void setListener(BukuListener listener) {
    this.listener = listener;
  }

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

  protected void fireOnChange() {
    if (listener != null) {
      listener.onChange(this);
    }
  }

  protected void fireOnInsert(Buku buku) {
    if (listener != null) {
      listener.onInsert(buku);
    }
  }

  protected void fireOnUpdate(Buku buku) {
    if (listener != null) {
      listener.onUpdate(buku);
    }
  }

  protected void fireOnDelete() {
    if (listener != null) {
      listener.onDelete();
    }
  }

  public void insertBuku() throws SQLException, BukuException {
    BukuDao dao = BukuinDB.getBukuDao();
    Buku buku = new Buku();
    buku.setKategoriid(this.kategoriid);
    buku.setJudul(this.judul);
    buku.setPenulis(this.penulis);
    buku.setPenerbit(this.penerbit);
    buku.setTahun_terbit(this.tahun_terbit);

    dao.insertBuku(buku);
    this.fireOnInsert(buku);
  }

  public void updateBuku() throws SQLException, BukuException {
    BukuDao dao = BukuinDB.getBukuDao();
    Buku buku = new Buku();
    buku.setId(this.id);
    buku.setKategoriid(this.kategoriid);
    buku.setJudul(this.judul);
    buku.setPenulis(this.penulis);
    buku.setPenerbit(this.penerbit);
    buku.setTahun_terbit(this.tahun_terbit);
    dao.updateBuku(buku);
    this.fireOnUpdate(buku);
  }

  public void deleteBuku() throws BukuException, SQLException {
    BukuDao dao = BukuinDB.getBukuDao();
    dao.deleteBuku(this.id);
    this.fireOnDelete();
  }

  public Buku getBuku() throws SQLException, BukuException {
    BukuDao dao = BukuinDB.getBukuDao();
    return dao.getBuku(this.id);
  }

  public void resetBuku() {
    this.id = 0;
    this.kategoriid = "";
    this.judul = "";
    this.penulis = "";
    this.penerbit = "";
    this.tahun_terbit = "";
  }
}
