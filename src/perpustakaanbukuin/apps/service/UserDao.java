/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.service;

import java.util.List;

import perpustakaanbukuin.apps.entity.User;
import perpustakaanbukuin.apps.exception.UserException;

/**
 *
 * @author IchsanN
 */
public interface UserDao {
    public void insertUser(User user) throws UserException;
    public void updateUser(User user) throws UserException;
    public void deleteUser(Integer uid) throws UserException;
    public User getUser(Integer uid) throws UserException;
    public User getUserByEmailPassword(String email, String password) throws UserException;
    public List<User> getAllUser() throws UserException;

}
