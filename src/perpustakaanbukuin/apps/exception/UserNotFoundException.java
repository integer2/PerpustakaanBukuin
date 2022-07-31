/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.exception;

/**
 *
 * @author Acer Notebook
 */
public class UserNotFoundException extends RuntimeException {
    @Override
    public String getMessage() {
        return "Username atau Password Salah!";
    }

}
