/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.controller;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import perpustakaanbukuin.apps.exception.BukuException;

import perpustakaanbukuin.apps.model.BukuModel;
import perpustakaanbukuin.apps.view.AdminKelolaBukuView;
import perpustakaanbukuin.apps.view.AdminMainView;
import perpustakaanbukuin.apps.view.modal.TambahBukuView;
import perpustakaanbukuin.apps.view.modal.UpdateBukuView;

/**
 *
 * @author IchsanN
 */
public class BukuController {

    private BukuModel bukuModel;

    public BukuModel getBukuModel() {
        return bukuModel;
    }

    public void setBukuModel(BukuModel bukuModel) {
        this.bukuModel = bukuModel;
    }

    public void insertBuku(TambahBukuView tambahBukuView) {
        String judul = tambahBukuView.getInputJudul().getText();
        String penulis = tambahBukuView.getInputPenulis().getText();
        String penerbit = tambahBukuView.getInputPenerbit().getText();
        String tahun_terbit = tambahBukuView.getInputTahunTerbit().getText();
        String kategoriid = tambahBukuView.getSelectKategori().getItemAt(tambahBukuView.getSelectKategori().getSelectedIndex());

        String[] kategori = kategoriid.split(" - ");
        String kategori_id = kategori[0];

        // validasi inputan
        if (judul.isEmpty() || penulis.isEmpty() || penerbit.isEmpty() || tahun_terbit.isEmpty() || kategori_id.isEmpty()) {
            JOptionPane.showMessageDialog(tambahBukuView, "Harap isi semua field");
        } else {
            bukuModel.setJudul(judul);
            bukuModel.setPenulis(penulis);
            bukuModel.setPenerbit(penerbit);
            bukuModel.setTahun_terbit(tahun_terbit);
            bukuModel.setKategoriid(kategori_id);
            try {
                bukuModel.insertBuku();
                tambahBukuView.resetForm();
                tambahBukuView.setVisible(false);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(tambahBukuView, e.getMessage());
            }
        }

    }

    public void updateBuku(UpdateBukuView updateBukuView) {
        String id = updateBukuView.getInputID().getText();
        String judul = updateBukuView.getInputJudul().getText();
        String penulis = updateBukuView.getInputPenulis().getText();
        String penerbit = updateBukuView.getInputPenerbit().getText();
        String tahun_terbit = updateBukuView.getInputTahunTerbit().getText();
        String kategoriid = updateBukuView.getSelectKategori().getItemAt(updateBukuView.getSelectKategori().getSelectedIndex());

        String[] kategori = kategoriid.split(" - ");
        String kategori_id = kategori[0];

        // validasi inputan
        if (id.isEmpty() || judul.isEmpty() || penulis.isEmpty() || penerbit.isEmpty() || tahun_terbit.isEmpty() || kategori_id.isEmpty()) {
            JOptionPane.showMessageDialog(updateBukuView, "Harap isi semua field");
        } else {
            bukuModel.setId(Integer.parseInt(id));
            bukuModel.setJudul(judul);
            bukuModel.setPenulis(penulis);
            bukuModel.setPenerbit(penerbit);
            bukuModel.setTahun_terbit(tahun_terbit);
            bukuModel.setKategoriid(kategori_id);
            try {
                bukuModel.updateBuku();
                JOptionPane.showMessageDialog(updateBukuView, "Data Buku Berhasil Diupdate");
                updateBukuView.resetForm();
                updateBukuView.setVisible(false);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(updateBukuView, e.getMessage());
            }
        }
    }

    public void deleteBuku(AdminKelolaBukuView view) {
        if (view.getTableKelolaBuku().getSelectedRowCount() == 0) {
            JOptionPane.showMessageDialog(view, "Pilih data yang akan diupdate");
        } else {
            if (view.getTableKelolaBuku().getSelectedRowCount() > 1) {
                JOptionPane.showMessageDialog(view, "Pilih hanya satu data yang akan diupdate");
            } else {
                Integer id = view.getTableBukuModel().get(view.getTableKelolaBuku().getSelectedRow()).getId();
                int value = JOptionPane.showConfirmDialog(view, "Apakah anda ingin menghapus data ini?");
                if (value == JOptionPane.OK_OPTION) {
                    bukuModel.setId(id);
                    try {
                        bukuModel.deleteBuku();
                        JOptionPane.showMessageDialog(view, "Data Buku Berhasil Dihapus");
                    } catch (BukuException | SQLException ex) {
                        JOptionPane.showMessageDialog(view, ex.getMessage());
                    }
                }
            }
        }

    }
}
