/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.controller;

import javax.swing.JOptionPane;

import perpustakaanbukuin.apps.model.BukuModel;
import perpustakaanbukuin.apps.view.AdminMainView;
import perpustakaanbukuin.apps.view.modal.TambahBukuView;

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

    public void updateBuku(AdminMainView mainView) {

    }

    public void deleteBuku(AdminMainView mainView) {

    }
}
