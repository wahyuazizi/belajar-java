package com.enigmacamp.custom_exception;

public class Main {
    public static void main(String[] args) {
        Rekening akun1 = new Rekening();
        akun1.setTabungan(1_500_000);

        System.out.println("Tabungan awal : " + akun1.getTabungan());

        try {
            akun1.tarikTunai(1_600_000);
            System.out.println("Penarikan berhasil");
        } catch (InvalidBalanceException e) {
            System.out.println("Gagal tarik tunai: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Input salah: " + e.getMessage());
        }

        System.out.println("Tabungan akhir: " + akun1.getTabungan());
        System.out.println("Selesai");
    }
}

