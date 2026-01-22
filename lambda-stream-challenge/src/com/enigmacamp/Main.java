package com.enigmacamp;

import com.enigmacamp.model.Customer;
import com.enigmacamp.services.Service;

public class Main {
    public static void main(String[] args) {
        Service service = new Service();


//      Total customer
        service.totalCustomer();
//        Total Balance
        service.totalBalanceAllNasabah();
//        Avg Good Balance
        service.avgGoodBalance();
//        Customer with lowest balance
        service.lowestBalance();
//        List of Poor status
        service.listOfPoorStatus();
//        Oldest Customer
        service.OldestCustomer();
    }
}