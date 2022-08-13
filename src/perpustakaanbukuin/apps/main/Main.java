/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.main;

import java.sql.Date;
import java.sql.SQLException;
import perpustakaanbukuin.apps.database.BukuinDB;
import perpustakaanbukuin.apps.entity.User;
import perpustakaanbukuin.apps.exception.UserException;
import perpustakaanbukuin.apps.service.UserDao;
import perpustakaanbukuin.apps.view.AuthMainView;

/**
 *
 * @author ASUS
 */
public class Main {

    public static void main(String[] args) throws UserException, SQLException {
        new AuthMainView();
    }
}
