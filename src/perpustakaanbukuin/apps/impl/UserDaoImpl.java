/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.impl;

import java.util.List;
import perpustakaanbukuin.apps.entity.User;
import perpustakaanbukuin.apps.exception.UserException;
import perpustakaanbukuin.apps.service.UserDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author IchsanN
 */
public class UserDaoImpl implements UserDao {

    private Connection connection;

    private final String insertUser = "CALL tambah_user(?, ?, ?, ?)";
    private final String updateUser = "CALL update_user(?, ?, ?, ?)";
    private final String deleteUser = "CALL delete_user(?)";
    private final String getUser = "CALL get_user(?)";
    private final String geteUserEmailPassword = "CALL get_user_EmailPassword(?, ?)";
    private final String getAllUser = "SELECT * FROM user WHERE roleid = 3";

    public UserDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void insertUser(User user) throws UserException {
        PreparedStatement statement = null;
        try {
            connection.setAutoCommit(false);
            statement = connection.prepareStatement(insertUser);
            statement.setInt(1, user.getRole_id());
            statement.setString(2, user.getNama());
            statement.setString(3, user.getEmail());
            statement.setString(4, user.getPassword());
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new UserException(ex.getMessage());
            }
            throw new UserException(e.getMessage());
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                throw new UserException(ex.getMessage());
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new UserException(e.getMessage());
                }
            }
        }
    }

    @Override
    public void updateUser(User user) throws UserException {
        PreparedStatement statement = null;
        try {
            connection.setAutoCommit(false);
            statement = connection.prepareStatement(updateUser);
            statement.setInt(1, user.getUid());
            statement.setString(2, user.getNama());
            statement.setString(3, user.getEmail());
            statement.setString(4, user.getPassword());
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new UserException(ex.getMessage());
            }
            throw new UserException(e.getMessage());
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                throw new UserException(ex.getMessage());
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new UserException(e.getMessage());
                }
            }
        }
    }

    @Override
    public void deleteUser(Integer uid) throws UserException {
        PreparedStatement statement = null;
        try {
            connection.setAutoCommit(false);
            statement = connection.prepareStatement(deleteUser);
            statement.setInt(1, uid);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new UserException(ex.getMessage());
            }
            throw new UserException(e.getMessage());
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                throw new UserException(ex.getMessage());
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new UserException(e.getMessage());
                }
            }
        }
    }

    @Override
    public User getUser(Integer uid) throws UserException {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(getUser);
            statement.setInt(1, uid);
            ResultSet resultSet = statement.executeQuery();

            User user = null;
            if (resultSet.next()) {
                user = new User();
                user.setUid(resultSet.getInt("uid"));
                user.setRole_id(resultSet.getInt("roleid"));
                user.setNama(resultSet.getString("nama"));
                user.setEmail(resultSet.getString("email"));
                user.setPassword(resultSet.getString("password"));
                user.setTanggal_dibuat(resultSet.getString("tanggal_dibuat"));
            }

            return user;

        } catch (SQLException e) {
            throw new UserException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new UserException(e.getMessage());
                }
            }
        }
    }

    @Override
    public User getUserByEmailPassword(String email, String password) throws UserException {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(geteUserEmailPassword);
            statement.setString(1, email);
            statement.setString(2, password);
            ResultSet resultSet = statement.executeQuery();

            User user = null;
            if (resultSet.next()) {
                user = new User();
                user.setUid(resultSet.getInt("uid"));
                user.setRole_id(resultSet.getInt("roleid"));
                user.setNama(resultSet.getString("nama"));
                user.setEmail(resultSet.getString("email"));
                user.setPassword(resultSet.getString("password"));
                user.setTanggal_dibuat(resultSet.getString("tanggal_dibuat"));
            }

            return user;

        } catch (SQLException e) {
            throw new UserException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new UserException(e.getMessage());
                }
            }
        }
    }

    @Override
    public List<User> getAllUser() throws UserException {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(getAllUser);
            ResultSet resultSet = statement.executeQuery();
            List<User> listUsers = new ArrayList<>();
            while(resultSet.next()) {
                User user = new User();
                user.setUid(resultSet.getInt("uid"));
                user.setNama(resultSet.getString("nama"));
                user.setRole_id(resultSet.getInt("roleid"));
                user.setEmail(resultSet.getString("email"));
                user.setTanggal_dibuat(resultSet.getString("tanggal_dibuat"));
                listUsers.add(user);
            }
            return listUsers;

        } catch (SQLException e) {
            throw new UserException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new UserException(e.getMessage());
                }
            }
        }
    }

}
