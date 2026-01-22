package com.enigmacamp;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input =  new Scanner(System.in);

        int usia = 0;

        try {
            System.out.println("Daftar sosmed. Masukkan Usia: ");
            usia =  input.nextInt();
            System.out.println("Usia: " + usia);
            if (usia <= 13 || usia > 150) {
                throw new IllegalArgumentException("Dibawah umur tidak bisa daftar");
            }
        } catch (InputMismatchException e){
            System.out.println("Input harus berupa angka");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            input.close();
        }
    }
}