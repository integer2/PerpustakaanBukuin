/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.impl;

import java.util.ArrayList;
import java.util.List;
import perpustakaanbukuin.apps.entity.Buku;
import perpustakaanbukuin.apps.exception.BukuException;
import perpustakaanbukuin.apps.service.BukuDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author IchsanN
 */
public class BukuDaoImpl implements BukuDao {
    
    private Connection connection;
    
    private final String insertBuku = "CALL tambah_buku(?, ?, ?, ?, ?)";
    private final String updateBuku = "CALL update_buku(?, ?, ?, ?, ?, ?)";
    private final String deleteBuku = "CALL delete_buku(?)";
    private final String getBuku = "CALL get_buku(?)";
    private final String getAllBuku = "SELECT * FROM buku";
    
    public BukuDaoImpl(Connection connection) {
        this.connection = connection;
    }
    
    @Override
    
    public void insertBuku(Buku buku) throws BukuException {
        PreparedStatement statement = null;
        try {
            connection.setAutoCommit(false);
            statement = connection.prepareStatement(insertBuku, Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, buku.getJudul());
            statement.setString(2, buku.getPenulis());
            statement.setString(3, buku.getPenerbit());
            statement.setString(4, buku.getTahun_terbit());
            statement.setString(5, buku.getKategoriid());
            statement.executeUpdate();
            
            ResultSet result = statement.getGeneratedKeys();
            if (result.next()) {
                buku.setId(result.getInt(1));
            }
            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new BukuException(ex.getMessage());
            }
            throw new BukuException(e.getMessage());
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                throw new BukuException(ex.getMessage());
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new BukuException(e.getMessage());
                }
            }
        }
    }
    
    @Override
    public void updateBuku(Buku buku) throws BukuException {
        PreparedStatement statement = null;
        try {
            connection.setAutoCommit(false);
            statement = connection.prepareStatement(updateBuku);
            statement.setInt(1, buku.getId());
            statement.setString(2, buku.getKategoriid());
            statement.setString(3, buku.getJudul());
            statement.setString(4, buku.getPenulis());
            statement.setString(5, buku.getPenerbit());
            statement.setString(6, buku.getTahun_terbit());
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new BukuException(ex.getMessage());
            }
            throw new BukuException(e.getMessage());
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                throw new BukuException(ex.getMessage());
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new BukuException(e.getMessage());
                }
            }
        }
    }
    
    @Override
    public void deleteBuku(Integer id) throws BukuException {
        PreparedStatement statement = null;
        try {
            connection.setAutoCommit(false);
            statement = connection.prepareStatement(deleteBuku);
            statement.setInt(1, id);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new BukuException(ex.getMessage());
            }
            throw new BukuException(e.getMessage());
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                throw new BukuException(ex.getMessage());
            }
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new BukuException(e.getMessage());
                }
            }
        }
    }
    
    @Override
    public Buku getBuku(Integer id) throws BukuException {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(getBuku);
            statement.setInt(1, id);
            ResultSet result = statement.executeQuery();
            if (result.next()) {
                Buku buku = new Buku();
                buku.setId(result.getInt("id"));
                buku.setJudul(result.getString("judul"));
                buku.setPenulis(result.getString("penulis"));
                buku.setPenerbit(result.getString("penerbit"));
                buku.setTahun_terbit(result.getString("tahun_terbit"));
                buku.setKategoriid(result.getString("kategoriid"));
                return buku;
            } else {
                return null;
            }
        } catch (SQLException e) {
            throw new BukuException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new BukuException(e.getMessage());
                }
            }
        }
    }
    
    @Override
    public List<Buku> getAllBuku() throws BukuException {
        PreparedStatement statement = null;
        List<Buku> listBuku = new ArrayList<>();
        try {
            statement = connection.prepareStatement(getAllBuku);
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                Buku buku = new Buku();
                buku.setId(result.getInt("id"));
                buku.setJudul(result.getString("judul"));
                buku.setPenulis(result.getString("penulis"));
                buku.setPenerbit(result.getString("penerbit"));
                buku.setTahun_terbit(result.getString("tahun_terbit"));
                buku.setKategoriid(result.getString("kategoriid"));
                listBuku.add(buku);
            }
            return listBuku;
        } catch (SQLException e) {
            throw new BukuException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new BukuException(e.getMessage());
                }
            }
        }
    }
    
}
