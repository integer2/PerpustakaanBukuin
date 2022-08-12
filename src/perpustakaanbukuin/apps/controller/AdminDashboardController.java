/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.controller;

import java.sql.SQLException;
import perpustakaanbukuin.apps.model.DataCounterModel;
import perpustakaanbukuin.apps.view.AdminDashboardView;

/**
 *
 * @author IchsanN
 */
public class AdminDashboardController {

    private DataCounterModel dataCounterModal;

    public DataCounterModel getDataCounterModal() {
        return dataCounterModal;
    }

    public void setDataCounterModal(DataCounterModel dataCounterModal) {
        this.dataCounterModal = dataCounterModal;
    }

    public void setCounter(AdminDashboardView dashboardView) throws SQLException {
        dataCounterModal.count();
        dashboardView.getTxtTotalBuku().setText(dataCounterModal.getTotal_buku().toString());
        dashboardView.getTxtTotalPeminjam().setText(dataCounterModal.getTotal_peminjam().toString());
        dashboardView.getTxtTotalPengguna().setText(dataCounterModal.getTotal_pengguna().toString());
    }

}
