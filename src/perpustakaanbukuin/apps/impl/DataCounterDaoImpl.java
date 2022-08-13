/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.impl;

import perpustakaanbukuin.apps.entity.DataCounter;
import perpustakaanbukuin.apps.service.DataCounterDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author IchsanN
 */
public class DataCounterDaoImpl implements DataCounterDao {

    private Connection connection;

    private final String getDataCounter = "SELECT * FROM view_data_counter";

    public DataCounterDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public DataCounter getDataCounter() {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(getDataCounter);
            ResultSet resultSet = statement.executeQuery();
            DataCounter dataCounter = null;
            while (resultSet.next()) {
                dataCounter = new DataCounter();
                dataCounter.setTotal_buku(resultSet.getInt("total_buku"));
                dataCounter.setTotal_peminjam(resultSet.getInt("total_peminjam"));
                dataCounter.setTotal_pengguna(resultSet.getInt("total_customer"));
            }
            return dataCounter;
        } catch (SQLException e) {
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                }
            }
        }

        return null;
    }

}
