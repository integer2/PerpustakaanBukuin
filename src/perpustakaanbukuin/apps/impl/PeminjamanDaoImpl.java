/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.impl;

import java.util.List;
import perpustakaanbukuin.apps.entity.Peminjaman;
import perpustakaanbukuin.apps.exception.PeminjamanException;
import perpustakaanbukuin.apps.service.PeminjamanDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import perpustakaanbukuin.apps.entity.Buku;
import perpustakaanbukuin.apps.entity.DetailPeminjaman;

/**
 *
 * @author IchsanN
 */
public class PeminjamanDaoImpl implements PeminjamanDao {

    private Connection connection;

    private final String getAllDataPeminjaman = "SELECT * FROM peminjaman";
    private final String getAllDetailPeminjaman = "SELECT * FROM view_detail_peminjaman";
    private final String getAllPeminjamanUser = "SELECT * FROM peminjaman WHERE uid = ? ";

    private final String insertPeminjaman = "INSERT INTO peminjaman (uid, status, tanggal_berakhir) VALUES (?, ?, ?)";
    private final String insertDetailPeminjaman = "INSERT INTO detail_peminjaman (kode_buku, no_peminjaman) VALUES (?, ?)";
    private final String kembalikanPinjaman = "UPDATE peminjaman SET status='Dikembalikan' WHERE id=?";

    private final String getCounterPinjamanUser = "SELECT COUNT(*) FROM sedang_dipinjam WHERE uid = ?";

    public PeminjamanDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Peminjaman> getAllDataPeminjaman() throws PeminjamanException {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(getAllDataPeminjaman);
            ResultSet result = statement.executeQuery();
            List<Peminjaman> list = new ArrayList<>();
            while (result.next()) {
                Peminjaman peminjaman = new Peminjaman();
                peminjaman.setNo_peminjaman(result.getInt("id"));
                peminjaman.setUid(result.getInt("uid"));
                peminjaman.setTanggal_berakhir(result.getString("tanggal_berakhir"));
                peminjaman.setTanggal_peminjaman(result.getString("tanggal_peminjaman"));
                peminjaman.setStatus(result.getString("status"));
                list.add(peminjaman);
            }
            return list;
        } catch (SQLException e) {
            throw new PeminjamanException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new PeminjamanException(e.getMessage());
                }
            }
        }
    }

    @Override
    public List<DetailPeminjaman> getAllDetailPeminjaman() throws PeminjamanException {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(getAllDetailPeminjaman);
            ResultSet result = statement.executeQuery();
            List<DetailPeminjaman> list = new ArrayList<>();
            while (result.next()) {
                DetailPeminjaman detailPeminjaman = new DetailPeminjaman();
                detailPeminjaman.setNo_peminjaman(result.getInt("no_peminjaman"));
                detailPeminjaman.setNama_peminjam(result.getString("nama_peminjam"));
                detailPeminjaman.setJudul(result.getString("judul_buku"));
                detailPeminjaman.setTgl_peminjaman(result.getString("tanggal_peminjaman"));
                detailPeminjaman.setTgl_kembali(result.getString("tanggal_kembali"));
                list.add(detailPeminjaman);
            }
            System.out.println(list.size());
            return list;
        } catch (SQLException e) {
            throw new PeminjamanException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new PeminjamanException(e.getMessage());
                }
            }
        }
    }

    @Override
    public void pinjamBuku(List<Buku> buku, Integer uid) throws PeminjamanException {
        PreparedStatement statement1 = null;
        PreparedStatement statement2 = null;
        PreparedStatement counterStmt = null;
        Date date = new Date();
        try {
            connection.setAutoCommit(false);
            counterStmt = connection.prepareStatement(getCounterPinjamanUser);
            counterStmt.setInt(1, uid);
            ResultSet counterResultSet = counterStmt.executeQuery();
            if (counterResultSet.next()) {
                if (counterResultSet.getInt(1) < 3) {
                } else {
                    throw new PeminjamanException("Anda Sudah Meminjam Sebanyak 3 Buku");
                }
            }

            statement1 = connection.prepareStatement(insertPeminjaman, Statement.RETURN_GENERATED_KEYS);
            statement1.setInt(1, uid);
            statement1.setString(2, "Dipinjam");
            java.util.Calendar c = java.util.Calendar.getInstance();
            c.add(java.util.Calendar.DATE, 7);
            java.util.Date d = c.getTime();
            java.sql.Date date1 = new java.sql.Date(d.getTime());
            statement1.setDate(3, date1);
            statement1.executeUpdate();

            int noPeminjaman = 0;
            ResultSet result = statement1.getGeneratedKeys();
            if (result.next()) {
                noPeminjaman = result.getInt(1);
            }

            for (int i = 0; i < buku.size(); i++) {
                statement2 = connection.prepareStatement(insertDetailPeminjaman);
                statement2.setInt(1, buku.get(i).getId());
                statement2.setLong(2, noPeminjaman);
                statement2.executeUpdate();
            }

            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new PeminjamanException(ex.getMessage());
            }
            throw new PeminjamanException(e.getMessage());
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                throw new PeminjamanException(ex.getMessage());
            }
            if (statement1 != null) {
                try {
                    statement1.close();
                } catch (SQLException e) {
                    throw new PeminjamanException(e.getMessage());
                }
            }
            if (statement2 != null) {
                try {
                    statement2.close();
                } catch (SQLException e) {
                    throw new PeminjamanException(e.getMessage());
                }
            }
        }
    }

    @Override
    public List<Peminjaman> getAllPeminjamanUser(Integer uid) throws PeminjamanException {
        PreparedStatement statement = null;
        try {
            statement = connection.prepareStatement(getAllPeminjamanUser);
            statement.setInt(1, uid);
            ResultSet result = statement.executeQuery();
            List<Peminjaman> list = new ArrayList<>();
            while (result.next()) {
                Peminjaman peminjaman = new Peminjaman();
                peminjaman.setNo_peminjaman(result.getInt("id"));
                peminjaman.setUid(result.getInt("uid"));
                peminjaman.setTanggal_berakhir(result.getString("tanggal_berakhir"));
                peminjaman.setTanggal_peminjaman(result.getString("tanggal_peminjaman"));
                peminjaman.setStatus(result.getString("status"));
                list.add(peminjaman);
            }
            return list;
        } catch (SQLException e) {
            throw new PeminjamanException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new PeminjamanException(e.getMessage());
                }
            }
        }
    }

    @Override
    public void kembalikanBuku(Integer noPeminjaman) throws PeminjamanException {
        PreparedStatement statement = null;
        try {
            connection.setAutoCommit(false);
            statement = connection.prepareStatement(kembalikanPinjaman);
            statement.setInt(1, noPeminjaman);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new PeminjamanException(e.getMessage());
        } finally {
            if (statement != null) {
                try {
                    statement.close();
                } catch (SQLException e) {
                    throw new PeminjamanException(e.getMessage());
                }
            }
        }
    }

}
