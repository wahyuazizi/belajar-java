package com.enigmacamp.field_method;

public class Car {
        String color;
        boolean isEngineOn;
        int fuel;
        final String brand = "Daihatsu";


        public void engineStart(){
            if(this.fuel > 0){
                isEngineOn = true;
                System.out.println("Engine is started");
            }else{
                System.out.println("Insufficient fuel");
            }
        }

    }
