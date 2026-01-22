package com.enigmacamp;

import java.util.InputMismatchException;

public class Throw {
    public static void main(String[] args) {
        cekUsia(-1);
    }

    static void cekUsia(int usia){
        try{
            if (usia <= 13 || usia > 150){
                throw new IllegalArgumentException("Masukkan input yang valid");
            }
            System.out.println("Umur valid. Umur: " + usia);
        }catch (InputMismatchException e){
            System.out.println("Masukkan angka");
        }
        catch (IllegalArgumentException e){
            System.out.println("Error : "+ e.getMessage());
        }
    }
}


