package com.azizi.service;

import com.azizi.entity.Buku;

import java.util.List;

public interface BukuService {
    Buku create(Buku buku);
    List<Buku> findAll();
    Buku update(Buku buku) throws Exception;
    void delete(int idBuku) throws Exception;
    Buku getById(int idBuku) throws Exception;
    List<Buku> searchByJudul(String keyword) throws  Exception;
//    void pinjamBuku(int idBuku) throws Exception;
//    void kembalikanBuku(int idBuku) throws Exception;
}
