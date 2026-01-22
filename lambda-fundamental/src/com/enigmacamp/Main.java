package com.enigmacamp;

import com.enigmacamp.lambda_intro.Calculation;
import com.enigmacamp.lambda_intro.Greeting;
import com.enigmacamp.lambda_intro.PrintAnything;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
//        Greeting greeting = new Greeting() {
//            @Override
//            public void sayHello() {
//                System.out.println("Hello");
//            }
//        };
//
//        greeting.sayHello();
//
//        with lambda
//        Greeting greetingWithLambda = () -> {
//            System.out.println("Hello with lambda");
//        };
//
//        greetingWithLambda.sayHello();
//        introduceUrSelf(
//                () -> System.out.println("Hello my name is Wahyu")
//        );

//        PrintAnything ourCompany = (name, age) -> {
//            System.out.println("Hello " + name);
//            System.out.println("Your Age is " + age);
//        };
//
//        ourCompany.doPrint("John", 25);

//        Lambda with return

//        Calculation subs = (firstNumber, secNumber) ->{
//          return firstNumber - secNumber;
//        };
//        Calculation subs = (firstNumber, secNumber) -> firstNumber - secNumber;
//
//        int result = subs.doCalculation(1, 2);
//        System.out.println(result);
//      Consumer
//        Consumer<String> ourCompany = currentCompany -> System.out.println("My company: " + currentCompany);
//        ourCompany.accept("Enigma Cipta Humanika");
//
//        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
//        Consumer<Integer> twiceNumber = number -> {
//            System.out.println(number*2);
//        };
//
//
//        numbers.forEach(twiceNumber);

//        Function
//        Function<Integer, Boolean> isOdd = number -> number % 2 == 1;
//        System.out.println("AVG is odd? " + isOdd.apply(1));

//        String lowerCaseString = "pt. enigma cipta humanika";
//        Function<String, String> upperCase = s -> s.toUpperCase();
//        String upper = upperCase.apply(lowerCaseString);
//        System.out.println(upper);

//        Lambda method reference
//        String lowerCaseString = "pt. enigma cipta humanika";
//        Function<String, String> upperCase = String::toUpperCase;
//        String upper = upperCase.apply(lowerCaseString);
//        System.out.println(upper);

//      SUPLIER
//        String lowerCaseString = "pt. enigma cipta humanika";
//        Supplier<String> upperCase2 = () -> lowerCaseString.toUpperCase();
//        System.out.println(upperCase2.get());

//        Predicate
//        Predicate<Integer> isGreaterThanTen = number -> number > 10;
//        boolean test = isGreaterThanTen.test(4);
//        System.out.println(test);

//      Kombinasikan
//        Menghitung saldo setelah pajak
        Function<Double, Double> calculateTax = amount -> {
            Double tax = amount * 0.2;
            return amount -tax;
        };

//      Cek
        Predicate<Double> isBalanceAboveThreshold = balance -> balance >= 5000;

//        Cetak hasil
        Consumer<Double> printResult = result -> System.out.println("Saldo Setelah Pajak: " + result);
        checkAndPrintBalance(50000.0, calculateTax, isBalanceAboveThreshold, printResult);
    }

    public static void checkAndPrintBalance(Double amount, Function<Double, Double> taxCalc, Predicate<Double> balancePred, Consumer<Double> balanceCons) {
        Double afterTax = taxCalc.apply(amount);

        if(balancePred.test(afterTax)) {
            balanceCons.accept(afterTax);
        }else{
            System.out.println("Balance tidak mencukupi");
        }
    }

//    static void introduceUrSelf(Greeting greeting){
//        greeting.sayHello();
//    }
}