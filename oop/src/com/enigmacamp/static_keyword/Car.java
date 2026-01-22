package com.enigmacamp.static_keyword;

public class Car {
    String color;
    boolean isEngineOn;
    int fuel;
    static String brand = "Daihatsu";


    public void engineStart(){
        if(this.fuel > 0){
            isEngineOn = true;
            System.out.println("Engine is started");
        }else{
            System.out.println("Insufficient fuel");
        }
    }

//    static method untuk mendapatkan nilai variabel
    public static String getBrand(){
        return Car.brand;
    }

    public static class Engine{
        String engineType = "Electrical";

        public void showEngineType() {
            System.out.println("Engine Type: " + this.engineType);
        }
    }

}
