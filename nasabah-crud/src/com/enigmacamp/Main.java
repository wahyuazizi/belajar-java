package com.enigmacamp;

import com.enigmacamp.console.NasabahApp;
import com.enigmacamp.repository.NasabahRepository;
import com.enigmacamp.service.impl.NasabahServiceImpl;
import com.enigmacamp.utils.InputHandler;

public class Main {
    public static void main(String[] args) {


        NasabahRepository repository = new NasabahRepository();
        NasabahServiceImpl nasabahService = new NasabahServiceImpl(repository);
        InputHandler inputHandler = new InputHandler();
        new NasabahApp(nasabahService, inputHandler).run();

    }
}