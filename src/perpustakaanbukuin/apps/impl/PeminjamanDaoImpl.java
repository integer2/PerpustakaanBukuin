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
import java.util.ArrayList;
import perpustakaanbukuin.apps.entity.DetailPeminjaman;

/**
 *
 * @author IchsanN
 */
public class PeminjamanDaoImpl implements PeminjamanDao {

    private Connection connection;

    private final String getAllDataPeminjaman = "SELECT * FROM peminjaman";
    private final String getAllDetailPeminjaman = "SELECT * FROM view_detail_peminjaman";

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

}
