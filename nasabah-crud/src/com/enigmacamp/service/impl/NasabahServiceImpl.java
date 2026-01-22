package com.enigmacamp.service.impl;

import com.enigmacamp.entity.Nasabah;
import com.enigmacamp.repository.NasabahRepository;
import com.enigmacamp.service.NasabahService;

import java.util.List;

public class NasabahServiceImpl implements NasabahService {

    protected NasabahRepository repository;

    public NasabahServiceImpl(NasabahRepository nasabahRepository) {
        this.repository = nasabahRepository;
    }
    @Override
    public Nasabah create(Nasabah nasabah) {
        return repository.create(nasabah);
    }

    @Override
    public List<Nasabah> list() {
        return repository.list();
    }

    @Override
    public Nasabah updateNasabah(Nasabah nasabah) throws Exception {
        return repository.updateNasabah(nasabah);
    }

    @Override
    public void deleteNasabah(int id) throws Exception {
        repository.deleteNasabah(id);

    }

    @Override
    public Nasabah getById(int id) throws Exception {
        return repository.getByID(id);
    }
}
