package com.enigmacamp.console;

import com.enigmacamp.entity.Nasabah;
import com.enigmacamp.service.impl.NasabahServiceImpl;
import com.enigmacamp.utils.InputHandler;

public class NasabahApp {

    private NasabahServiceImpl service;
    private InputHandler inputHandler;

    public NasabahApp(NasabahServiceImpl service, InputHandler inputHandler) {
        this.service = service;
        this.inputHandler = inputHandler;
    }

    public void run() {
        while (true) {
            showMenu();
            int choice = inputHandler.getInt("Pilih menu (1-6): ");

            switch (choice) {
                case 1:
                    tambahNasabah();
                    break;
                case 2:
                    lihatSemuaNasabah();
                    break;
                case 3:
                    updateNasabah();
                    break;
                case 4:
                    hapusNasabah();
                    break;
                case 5:
                    cariNasabahBerdasarkanID();
                    break;
                case 6:
                    keluar();
                    return;
                default:
                    System.out.println("Pilihan tidak valid");
                    break;
            }
        }
    }

    private void showMenu() {
        System.out.println("=== Menu ===");
        System.out.println("1. Tambah Nasabah");
        System.out.println("2. Tampilkan Semua Nasabah");
        System.out.println("3. Update Nasabah");
        System.out.println("4. Hapus Nasabah");
        System.out.println("5. Pencarian nasabah Berdasarkan ID");
        System.out.println("6. Keluar");
    }

    private void tambahNasabah() {
        String fullname = inputHandler.getString("Nama lengkap: ");
        String phoneNumber = inputHandler.getString("Nomor Telepon: ");
        String nik = inputHandler.getString("NIK: ");
        String birthDate = inputHandler.getString("Tanggal Lahir (yyyy-mm-dd): ");

        Nasabah newNasabah = new Nasabah(fullname, phoneNumber, nik, birthDate);
        Nasabah nasabahCreated = service.create(newNasabah);
        System.out.println("Berhasil membuat nasabah baru: " + nasabahCreated);
    }

    public void lihatSemuaNasabah() {
        System.out.println("=== Semua Nasabah ===");
        service.list().forEach(System.out::println);
    }

    public void updateNasabah() {
        System.out.println("=== Update Nasabah ===");
        int updateId = inputHandler.getInt("ID Nasabah yang akan diupdate: ");
        String fullname = inputHandler.getString("Nama lengkap: ");
        String phoneNumber = inputHandler.getString("Nomor Telepon: ");
        String nik = inputHandler.getString("NIK: ");
        String birthDate = inputHandler.getString("Tanggal Lahir (yyyy-mm-dd): ");

        Nasabah updatedNasabah = new Nasabah(updateId, fullname, phoneNumber, nik, birthDate);

        try {
            Nasabah nasabahUpdated = service.updateNasabah(updatedNasabah);
            System.out.println("Nasabah berhasil diupdate: ");
            System.out.println(nasabahUpdated);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void hapusNasabah() {
        int deleteID = inputHandler.getInt("ID Nasabah yang akan dihapus: ");
        try {
            service.deleteNasabah(deleteID);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void cariNasabahBerdasarkanID() {
        int getID = inputHandler.getInt("ID Nasabah yang akan dicari: ");
        try {
            Nasabah nasabahByID = service.getById(getID);
            System.out.println("Nasabah berhasil ditemukan: ");
            System.out.println(nasabahByID);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void keluar() {
        System.out.println("=== Terima kasih ===");
    }



}
