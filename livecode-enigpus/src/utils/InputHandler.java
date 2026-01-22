package utils;

import java.util.Scanner;

public class InputHandler {
    private Scanner scanner;

    public InputHandler() {
        this.scanner = new Scanner(System.in);
    }

    public int getInt(String message){
        System.out.println(message);
        while(!scanner.hasNextInt()){
            System.out.println("Input must be an integer");
            scanner.next();
            System.out.println(message);
        }
        int result  = scanner.nextInt();
        scanner.nextLine();
        return result;
    }

    public String getString(String message){
        System.out.println(message);
        return  scanner.nextLine();
    }

    public char getChar(String message){
        System.out.println(message);
        return  scanner.nextLine().charAt(0);
    }
}
