/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaanbukuin.apps.service;

import java.util.List;
import perpustakaanbukuin.apps.entity.DetailPeminjaman;
import perpustakaanbukuin.apps.entity.Peminjaman;
import perpustakaanbukuin.apps.entity.Buku;
import perpustakaanbukuin.apps.exception.PeminjamanException;

/**
 *
 * @author IchsanN
 */
public interface PeminjamanDao {

    public List<Peminjaman> getAllDataPeminjaman() throws PeminjamanException;

    public List<DetailPeminjaman> getAllDetailPeminjaman() throws PeminjamanException;

    public void pinjamBuku(List<Buku> buku, Integer uid) throws PeminjamanException;
    
    public void kembalikanBuku(Integer noPeminjaman) throws PeminjamanException;
    
    public List<Peminjaman> getAllPeminjamanUser(Integer uid) throws PeminjamanException;
}
