package com.enigmacamp.custom_exception;

public class Rekening {
    private double tabungan;

    public Rekening(double tabungan) {
        this.tabungan = tabungan;
    }

    public Rekening() {
    }

    public double getTabungan() {
        return tabungan;
    }

    public void setTabungan(double tabungan) {
        this.tabungan = tabungan;
    }

    public void tarikTunai(double nominal) throws InvalidBalanceException {
        if (nominal <= 0) {
            throw new IllegalArgumentException("Nominal harus lebih dari 0");
        }

        if (nominal > tabungan) {
            throw new InvalidBalanceException("Saldo tidak mencukupi");
        }

        tabungan -= nominal;
    }

    @Override
    public String toString() {
        return "Rekening{" + "tabungan=" + tabungan + '}';
    }
}
