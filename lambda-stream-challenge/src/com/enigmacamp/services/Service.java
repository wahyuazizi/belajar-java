package com.enigmacamp.services;

import com.enigmacamp.model.Customer;

import javax.swing.text.html.Option;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class Service {

/*
       Tugas:
    1. Hitung Jumlah Nasabah: Cari tahu berapa banyak nasabah yang dimiliki bank.
    2. Total Saldo Nasabah: Hitung total saldo tabungan dari semua nasabah.
    3. Rata-Rata Saldo Nasabah yang Baik: Cari rata-rata saldo tabungan nasabah yang memiliki status kredit "baik".
    4. Nasabah dengan Saldo Terendah: Temukan nasabah yang memiliki saldo tabungan terendah.
    5. Daftar Nasabah dengan Status Kredit Buruk: Dapatkan daftar nama nasabah yang memiliki status kredit "buruk".
    6. Nasabah Terlama: Temukan nasabah yang umurnya paling tua.

 */

    List<Customer> customersData = List.of(
            new Customer("Budi", 23, 4500.00, "Good"),
            new Customer("Daniel", 25, 2500.00, "Neutral"),
            new Customer("Christoper", 21, 2000.00, "Neutral"),
            new Customer("Gani", 30, 1200.00, "Neutral"),
            new Customer("Korvus", 35, 3700.00, "Good"),
            new Customer("Gon", 21, 700.00, "Poor"),
            new Customer("Rudi", 23, 3400.00, "Good"),
            new Customer("Slamet", 28, 200.00, "Poor"),
            new Customer("Bambang", 26, 5500.00, "Good"),
            new Customer("Catleya", 26, 4500.00, "Good"),
            new Customer("Doni", 23, 100.00, "Poor"),
            new Customer("Cindy", 23, 3300.00, "Good")
    );

//    No.1 Hitung jumlah nasabah

    public void totalCustomer() {
        int totalCustomer = customersData.size();
        System.out.println("Total Customer: "+totalCustomer);
    }

//    No.2 Total Saldo Nasabah: Hitung total saldo tabungan dari semua nasabah.
    public void totalBalanceAllNasabah(){
        double totalBalance = customersData.stream()
                .mapToDouble(Customer::getSavingsBalance).sum();
        System.out.println("Total Balance All Nasabah: "+totalBalance);
    }

//  3. Rata-Rata Saldo Nasabah yang Baik: Cari rata-rata saldo tabungan nasabah yang memiliki status kredit "baik".
    public void avgGoodBalance(){
        double countAvg = customersData.stream()
                .filter(customersData -> Objects.equals(customersData.getCreditStatus(), "Good"))
                .mapToDouble(Customer::getSavingsBalance).average().getAsDouble();

        System.out.println("Good Status Average: "+countAvg);
    }

//    4. Nasabah dengan Saldo Terendah: Temukan nasabah yang memiliki saldo tabungan terendah.

    public void lowestBalance(){
        Optional<Customer> customerWithLowestBalance = customersData.stream()
                .filter(c->c.getCreditStatus()=="Poor")
                .min(Comparator.comparingDouble(Customer::getSavingsBalance));

        System.out.println("Customer with the lowest Balance: "+customerWithLowestBalance.get());
    }

//    No. 5 Daftar Nasabah dengan Status Kredit Buruk: Dapatkan daftar nama nasabah yang memiliki status kredit "buruk".
    public void listOfPoorStatus(){
        List<Customer> listPoorStatus = customersData.stream()
                .filter(c-> Objects.equals(c.getCreditStatus(), "Poor"))
                .toList();

        System.out.println("List of Poor Status Customer: "+listPoorStatus);
    }

//    No.6 Nasabah Terlama: Temukan nasabah yang umurnya paling tua.
    public void OldestCustomer(){
        Optional<Customer> findOldest = customersData.stream()
                .max(Comparator.comparingInt(Customer::getAge));

        System.out.println("The oldest Customer: "+findOldest.get());
    }

}
