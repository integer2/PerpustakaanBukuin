/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.database;

import com.mysql.jdbc.jdbc2.optional.MysqlDataSource;
import java.sql.Connection;
import java.sql.SQLException;
import perpustakaanbukuin.apps.impl.BukuDaoImpl;
import perpustakaanbukuin.apps.impl.DataCounterDaoImpl;
import perpustakaanbukuin.apps.impl.KategoriBukuDaoImpl;
import perpustakaanbukuin.apps.impl.PeminjamanDaoImpl;
import perpustakaanbukuin.apps.impl.UserDaoImpl;
import perpustakaanbukuin.apps.service.BukuDao;
import perpustakaanbukuin.apps.service.DataCounterDao;
import perpustakaanbukuin.apps.service.KategoriBukuDao;
import perpustakaanbukuin.apps.service.PeminjamanDao;
import perpustakaanbukuin.apps.service.UserDao;

/**
 *
 * @author Pauli Yudha Gultom
 */
public class BukuinDB {

    private static Connection connection;
    private static UserDao userDao;
    private static DataCounterDao dataCounterDao;
    private static BukuDao bukuDao;
    private static KategoriBukuDao kategoriBukuDao;
    private static PeminjamanDao peminjamanDao;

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

    public static BukuDao getBukuDao() throws SQLException {
        if (bukuDao == null) {
            bukuDao = new BukuDaoImpl(getConnection());
        }
        return bukuDao;
    }

    public static KategoriBukuDao getKategoriBukuDao() throws SQLException {
        if (kategoriBukuDao == null) {
            kategoriBukuDao = new KategoriBukuDaoImpl(getConnection());
        }
        return kategoriBukuDao;
    }

    public static PeminjamanDao getPeminjamanDao() throws SQLException {
        if (peminjamanDao == null) {
            peminjamanDao = new PeminjamanDaoImpl(getConnection());
        }
        return peminjamanDao;
    }
}
