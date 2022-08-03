/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.database;

import com.mysql.jdbc.jdbc2.optional.MysqlDataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author Pauli Yudha Gultom
 */
public class BukuinDB {
     private static Connection connection;
    
  
    
    public static Connection getConnection() throws SQLException{
    
    if (connection == null){
        
        MysqlDataSource dataSource = new MysqlDataSource();
    
        dataSource.setURL("jdbc:mysql://localhost:3306/bukuinii_db");
        dataSource.setUser("root");
        dataSource.setPassword("");
        
        connection = (Connection) dataSource.getConnection();
}
    return connection;
}

   
}

