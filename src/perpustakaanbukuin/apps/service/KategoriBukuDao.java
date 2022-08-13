package perpustakaanbukuin.apps.service;

import java.util.List;
import perpustakaanbukuin.apps.entity.KategoriBuku;
import perpustakaanbukuin.apps.exception.KategoriBukuException;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author IchsanN
 */
public interface KategoriBukuDao {
    public List<KategoriBuku> getAllKategori() throws KategoriBukuException;
    public KategoriBuku getKategori(String id) throws KategoriBukuException;
}
