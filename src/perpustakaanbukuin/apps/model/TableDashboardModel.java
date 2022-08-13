/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.model;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import java.util.List;
import perpustakaanbukuin.apps.entity.Peminjaman;

/**
 *
 * @author IchsanN
 */
public class TableDashboardModel extends AbstractTableModel {

    List<Peminjaman> list = new ArrayList<>();

    public void setList(List<Peminjaman> list) {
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
                return list.get(i).getUid();
            case 2:
                return list.get(i).getTanggal_peminjaman();
            case 3:
                return list.get(i).getTanggal_berakhir();
            case 4:
                return list.get(i).getStatus();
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
                return "User ID";
            case 2:
                return "Tanggal Peminjaman";
            case 3:
                return "Tanggal Berakhir";
            case 4:
                return "Status";
            default:
                return null;
        }
    }

    public Peminjaman get(int i) {
        return list.get(i);
    }

}
