package com.azizi.service.impl;

import com.azizi.entity.Buku;
import com.azizi.service.BukuService;

import java.util.ArrayList;
import java.util.List;

public class BukuServiceImpl implements BukuService {
    private ArrayList<Buku> bukuArrayList = new ArrayList<>();
    private int idBuku;

    public BukuServiceImpl() {
        this.create(new Buku("Naruto", "Kishimoto", "NA123", 1999, 200));
        this.create(new Buku("Vigilante", "Author JP", "VG123", 2016, 120));
    }

    @Override
    public Buku create(Buku buku) {
        buku.setId(idBuku++);
        bukuArrayList.add(buku);
        return buku;
    }

    @Override
    public List<Buku> findAll() {
        if(!bukuArrayList.isEmpty()){
            return bukuArrayList;
        }else{
            System.out.println("Buku tidak ditemukan");
        }
        return null;
    }

    @Override
    public Buku update(Buku buku) throws Exception {
        for(int j = 0; j < bukuArrayList.size(); j++){
            if(bukuArrayList.get(j).getId() == buku.getId()){
                bukuArrayList.set(j, buku);
                return bukuArrayList.get(j);
            }
        }
        throw new  Exception("Buku tidak ditemukan");
    }

    @Override
    public void delete(int idBuku) throws Exception {
        for(Buku buku : bukuArrayList){
            if(buku.getId() == idBuku){
                bukuArrayList.remove(buku);
                System.out.println("Buku Berhasil dihapus");
            }
        }
        throw new  Exception("Buku tidak ditemukan");
    }

    @Override
    public Buku getById(int idBuku) throws Exception {
        for(Buku buku : bukuArrayList){
            if(buku.getId() == idBuku){
                System.out.println("Buku berhasil ditemukan: ");
                return buku;
            }
        }
        throw new  Exception("Buku tidak ditemukan");
    }

    @Override
    public List<Buku> searchByJudul(String keyword) throws Exception {
        List<Buku> result = new ArrayList<>();
        for(Buku buku : bukuArrayList){
            if(buku.getJudul().toLowerCase().contains(keyword.toLowerCase())){
                result.add(buku);
            }
        }
        if(result.isEmpty()){
            throw new Exception("Buku tidak ditemukan");
        }
        return result;
    }

//    @Override
//    public void pinjamBuku(int idBuku) throws Exception {
//        for(Buku buku : bukuArrayList){
//            if(buku.getId() == idBuku){
//                System.out.println("Buku berhasil dipinjam");
//                int stok = buku.getJumlahStok();
//                buku.setJumlahStok(stok-1);
//            }
//        }
//        throw new  Exception("Buku tidak ditemukan");
//    }
//
//    @Override
//    public void kembalikanBuku(int idBuku) throws Exception {
//        for(Buku buku : bukuArrayList){
//            if(buku.getId() == idBuku){
//                System.out.println("Buku berhasil dikembalikan");
//                int stok = buku.getJumlahStok();
//                buku.setJumlahStok(stok+1);
//            }
//        }
//        throw new Exception("Buku tidak ditemukan");
//    }
}
