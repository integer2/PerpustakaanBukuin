/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.database;

import com.mysql.jdbc.jdbc2.optional.MysqlDataSource;
import java.sql.Connection;
import java.sql.SQLException;
import perpustakaanbukuin.apps.impl.DataCounterDaoImpl;
import perpustakaanbukuin.apps.impl.UserDaoImpl;
import perpustakaanbukuin.apps.service.DataCounterDao;
import perpustakaanbukuin.apps.service.UserDao;

/**
 *
 * @author Pauli Yudha Gultom
 */
public class BukuinDB {

    private static Connection connection;
    private static UserDao userDao;
    private static DataCounterDao dataCounterDao;

    public static Connection getConnection() throws SQLException {

        if (connection == null) {

            MysqlDataSource dataSource = new MysqlDataSource();

            dataSource.setURL("jdbc:mysql://localhost:3306/bukuin_db");
            dataSource.setUser("root");
            dataSource.setPassword("");

            connection = (Connection) dataSource.getConnection();
        }
        return connection;
    }

    public static UserDao getUserDao() throws SQLException {
        if (userDao == null) {
            userDao = new UserDaoImpl(getConnection());
        }
        return userDao;
    }

    public static DataCounterDao getDataCounterDao() throws SQLException {
        if (dataCounterDao == null) {
            dataCounterDao = new DataCounterDaoImpl(getConnection());
        }
        return dataCounterDao;
    }
}
