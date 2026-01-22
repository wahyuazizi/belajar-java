package com.azizi.console;

import com.azizi.entity.Buku;
import com.azizi.service.impl.BukuServiceImpl;
import com.azizi.utils.InputHandler;

import java.util.List;

public class BukuApp {
    private BukuServiceImpl bukuService;
    private InputHandler inputHandler;

    public BukuApp(BukuServiceImpl bukuService, InputHandler inputHandler) {
        this.bukuService = bukuService;
        this.inputHandler = inputHandler;
    }

    public void run(){
        while(true){
            showMenu();
            int pilihan = inputHandler.getInt("Pilih menu (1-8): ");
            switch (pilihan){
                case 1:
                    tambahBuku();
                    break;
                case 2:
                    lihatSemuaBuku();
                    break;
                case 3:
                    cariBukuBerdasarkanJudul();
                    break;
                case 4:
                    cariBukuBerdasarkanID();
                    break;
                case 5:
                    updateBuku();
                    break;
                case 6:
                    hapusBuku();
                    break;
                case 7:
                    keluar();
                    return;
                default:
                    System.out.println("Invalid input");
                    break;
            }
        }
    }

    private void showMenu(){
        String menuFormat = """
                === Sistem Perpustakaan ===
                1. Tambah Buku Baru
                2. Tampilkan Semua Buku
                3. Cari Buku Berdasarkan Judul
                4. Cari Buku Berdasarkan ID
                5. Update Data Buku
                6. Hapus Buku
                7. Keluar
                """;

        System.out.println(menuFormat);
    }

    private void tambahBuku(){
        String judul = inputHandler.getString("Judul: ");
        String pengarang = inputHandler.getString("Pengarang: ");
        String isbn = inputHandler.getString("Isbn: ");
        Integer tahunTerbit = inputHandler.getInt("TahunTerbit: ");
        Integer jumlahStok = inputHandler.getInt("JumlahStok: ");

        Buku bukuBaru = new Buku(judul,  pengarang, isbn, tahunTerbit, jumlahStok);
        Buku buatBuku = bukuService.create(bukuBaru);

        System.out.println("Berhasil memasukkan buku baru: "+ buatBuku);
    }

    private void lihatSemuaBuku(){
        System.out.println("=== Semua Buku ===");
        bukuService.findAll().forEach(System.out::println);
    }

    public void updateBuku(){
        System.out.println("=== Update Buku ===");
        Integer idBuku = inputHandler.getInt("ID Buku yang ingin diupdate: ");
        String judul = inputHandler.getString("Judul: ");
        String pengarang = inputHandler.getString("Pengarang: ");
        String isbn = inputHandler.getString("Isbn: ");
        Integer tahunTerbit = inputHandler.getInt("TahunTerbit: ");
        Integer jumlahStok = inputHandler.getInt("JumlahStok: ");

        Buku updatedBuku = new Buku(idBuku, judul, pengarang, isbn, tahunTerbit, jumlahStok);

        try{
            Buku bukuUpdated = bukuService.update(updatedBuku);
            System.out.println("Buku yang berhasil diupdate: "+ bukuUpdated);
            System.out.println(bukuUpdated);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void hapusBuku(){
        int deleteID = inputHandler.getInt("ID Buku yang ingin dihapus: ");
        try {
            bukuService.delete(deleteID);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void cariBukuBerdasarkanID(){
        int getID =  inputHandler.getInt("ID Buku yang ingin dicari: ");
        try {
            Buku bukuByID = bukuService.getById(getID);
            System.out.println(bukuByID);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public  void cariBukuBerdasarkanJudul(){
        String judulBuku = inputHandler.getString("Judul: ");
        try {
            List BukuByJudul = bukuService.searchByJudul(judulBuku);
            System.out.println("Buku berhasil ditemukan: ");
            System.out.println(BukuByJudul);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
//
//    public void pinjamBuku(){
//        int getID =  inputHandler.getInt("ID Buku yang ingin dipinjam: ");
//        try {
//            bukuService.pinjamBuku(getID);
//            System.out.println("Buku yang berhasil dipinjam hingga 1 minggu kedepan");
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }
//    }
//
//    public void kembalikanBuku(){
//        int getID = inputHandler.getInt("ID Buku yang ingin dikembalikan: ");
//        try {
//            bukuService.kembalikanBuku(getID);
//            System.out.println("Buku berhasil dikembalikan. Terima Kasih");
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//        }
//    }
//
    public void keluar(){
        System.out.println("=== Terima Kasih ===");
    }
}
