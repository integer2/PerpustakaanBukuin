/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import perpustakaanbukuin.apps.entity.KategoriBuku;
import perpustakaanbukuin.apps.exception.KategoriBukuException;
import perpustakaanbukuin.apps.service.KategoriBukuDao;

/**
 *
 * @author IchsanN
 */
public class KategoriBukuDaoImpl implements KategoriBukuDao {

    private Connection connection;

    private final String getAllKategori = "SELECT * FROM kategori_buku";
    private final String getKategori = "SELECT * FROM kategori_buku WHERE id = ?";

    public KategoriBukuDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<KategoriBuku> getAllKategori() throws KategoriBukuException {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(getAllKategori);
            ResultSet result = statement.executeQuery();
            List<KategoriBuku> list = new ArrayList<>();
            while (result.next()) {
                KategoriBuku kategori = new KategoriBuku();
                kategori.setId(result.getString("id"));
                kategori.setNama(result.getString("nama"));
                list.add(kategori);
            }
            return list;
        } catch (SQLException e) {
            throw new KategoriBukuException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException ex) {
                    throw new KategoriBukuException(ex.getMessage());
                }
            }
        }
    }

    @Override
    public KategoriBuku getKategori(String id) throws KategoriBukuException {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(getKategori);
            statement.setString(1, id);
            ResultSet result = statement.executeQuery();
            KategoriBuku kategori = null;
            if (result.next()) {
                kategori = new KategoriBuku();
                kategori.setId(result.getString("id"));
                kategori.setNama(result.getString("nama"));
            }
            return kategori;
        } catch (SQLException e) {
            throw new KategoriBukuException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException ex) {
                    throw new KategoriBukuException(ex.getMessage());
                }
            }
        }
    }
}
