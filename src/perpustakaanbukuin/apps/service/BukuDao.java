/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.service;

import java.util.List;
import perpustakaanbukuin.apps.entity.Buku;
import perpustakaanbukuin.apps.exception.BukuException;

/**
 *
 * @author IchsanN
 */
public interface BukuDao {

    public void insertBuku(Buku buku) throws BukuException;

    public void updateBuku(Buku buku) throws BukuException;

    public void deleteBuku(Integer id) throws BukuException;

    public Buku getBuku(Integer id) throws BukuException;

    public List<Buku> getAllBuku() throws BukuException;
}
