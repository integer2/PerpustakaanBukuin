/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import perpustakaanbukuin.apps.entity.DetailPeminjaman;

/**
 *
 * @author IchsanN
 */
public class TableDetailPeminjamanModel extends AbstractTableModel {

    List<DetailPeminjaman> list = new ArrayList<>();

    public void setList(List<DetailPeminjaman> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int i, int i1) {
        switch (i1) {
            case 0:
                return list.get(i).getNo_peminjaman();
            case 1:
                return list.get(i).getNama_peminjam();
            case 2:
                return list.get(i).getJudul();
            case 3:
                return list.get(i).getTgl_peminjaman();
            case 4:
                return list.get(i).getTgl_kembali();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int i) {
        switch (i) {
            case 0:
                return "No Peminjaman";
            case 1:
                return "Nama Peminjam";
            case 2:
                return "Judul Buku";
            case 3:
                return "Tanggal Peminjaman";
            case 4:
                return "Tanggal Harus Kembali";
            default:
                return null;
        }
    }

}
