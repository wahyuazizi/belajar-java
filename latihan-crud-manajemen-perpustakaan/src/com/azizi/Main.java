package com.azizi;

import com.azizi.console.BukuApp;
import com.azizi.service.impl.BukuServiceImpl;
import com.azizi.utils.InputHandler;

public class Main {
    public static void main(String[] args) {
        BukuServiceImpl bukuService = new BukuServiceImpl();
        InputHandler  inputHandler = new InputHandler();

        new BukuApp(bukuService, inputHandler).run();

    }
}