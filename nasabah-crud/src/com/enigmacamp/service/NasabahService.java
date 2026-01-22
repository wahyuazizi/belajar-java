package com.enigmacamp.service;

import com.enigmacamp.entity.Nasabah;

import java.util.List;

public interface NasabahService {
    Nasabah create(Nasabah nasabah);
    List<Nasabah> list();
    Nasabah updateNasabah(Nasabah nasabah) throws Exception;
    void deleteNasabah(int id) throws Exception;
    Nasabah getById(int id) throws Exception;
}
