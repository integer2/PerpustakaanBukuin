/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

import perpustakaanbukuin.apps.entity.User;

/**
 *
 * @author IchsanN
 */
public class TablePenggunaModel extends AbstractTableModel {

    List<User> list = new ArrayList<>();

    public void setList(List<User> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return 3;
    }

    @Override
    public Object getValueAt(int i, int i1) {
        switch (i1) {
            case 0:
                return list.get(i).getNama();
            case 1:
                return list.get(i).getEmail();
            case 2:
                return list.get(i).getTanggal_dibuat();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int i) {
        switch (i) {
            case 0:
                return "Nama";
            case 1:
                return "Email";
            case 2:
                return "Tanggal Dibuat";
            default:
                return null;
        }
    }

}
