/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

import perpustakaanbukuin.apps.entity.Buku;

/**
 *
 * @author IchsanN
 */
public class TableBukuModel extends AbstractTableModel {

    List<Buku> listBuku = new ArrayList<>();

    public void setListBuku(List<Buku> listBuku) {
        this.listBuku = listBuku;
    }

    @Override
    public int getRowCount() {
        return listBuku.size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int i, int i1) {
        switch (i1) {
            case 0:
                return listBuku.get(i).getId();
            case 1:
                return listBuku.get(i).getKategoriid();
            case 2:
                return listBuku.get(i).getJudul();
            case 3:
                return listBuku.get(i).getPenulis();
            case 4:
                return listBuku.get(i).getPenerbit();
            case 5:
                return listBuku.get(i).getTahun_terbit();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int i) {
        switch (i) {
            case 0:
                return "No Buku";
            case 1:
                return "ID Kategori";
            case 2:
                return "Judul";
            case 3:
                return "Penulis";
            case 4:
                return "Penerbit";
            case 5:
                return "Tahun Terbit";
            default:
                return null;
        }
    }

    public boolean add(Buku e) {
        try {
            return listBuku.add(e);
        } finally {
            this.fireTableRowsInserted(0, this.getRowCount() - 1);
        }
    }

    public Buku get(int i) {
        return listBuku.get(i);
    }

    public Buku set(int i, Buku e) {
        try {
            return listBuku.set(i, e);
        } finally {
            try {
                this.fireTableRowsUpdated(i, i);
            } catch (Exception ex) {
                System.out.println(ex);
            }
        }
    }

    public Buku remove(int i) {
        try {
            return listBuku.remove(i);
        } finally {
            try {
                this.fireTableRowsDeleted(0, this.getRowCount() - 1);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public void set(Buku buku) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
