package com.enigmacamp;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        readOrCreateFile();
//        readFile();
//        writeFile();
//        deleteLine("Ini Java IO");
//        deleteLineFromFile(3);
        deleteLineFromFile("4");
    }


    private static void readOrCreateFile() {
        File file = new File("data.txt");
        if(!file.exists()){
            try{
                if(file.createNewFile()){
                    System.out.println("File created: " + file.getName());;
                }else{
                    System.out.println("Failed");
                }
            } catch (IOException e){
                System.out.println(e.getMessage());
            }
        }else{
            System.out.println("File exists: " + file.getName());
        }
    }

    static void readFile(){
        File file = new File("data.txt");
        if(file.exists()){
            try(BufferedReader br = new BufferedReader(new FileReader(file))){
                String line;
                while((line = br.readLine()) != null){
                    System.out.println(line);
                }
            }catch(IOException e){
                e.printStackTrace();
            }
        }else{
            System.out.println("File does not exist: " + file.getName());
        }
    }

    static void writeFile(){
        File file = new File("data.txt");
        if(file.exists()){
            try(BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))){
                bw.write("Halooo");
                bw.newLine();
                bw.write("Ini Java IO");
                System.out.println("Berhasil buat");
            }catch (IOException e){
                e.printStackTrace();
            }
        }else{
            System.out.println("File does not exist: " + file.getName());
        }
    }

    static void deleteLineFromFile(int lineNumber){
        File file = new File("data.txt");
        if(!file.exists()){
            System.out.println("File does not exist: " + file.getName());
            return;
        }

        List<String> lines = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            int currentLine = 1;
            while((line = br.readLine()) != null){
                if(currentLine != lineNumber){
                    lines.add(line);
                }
                currentLine++;
            }
            try(BufferedWriter bw = new BufferedWriter(new FileWriter(file))){
                for(String printLine : lines){
                    bw.write(printLine);
                    bw.newLine();
                }
                System.out.println("Delete from line " + lineNumber + "is successful");
            }catch (IOException e){
                e.printStackTrace();
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    static void deleteLineFromFile(String startingCharacter){
        File file = new File("data.txt");
        if(!file.exists()){
            System.out.println("File does not exist: " + file.getName());
            return;
        }

        List<String> lines = new ArrayList<>();
        boolean found = false;

        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while((line = br.readLine()) != null){
//                tambah baris dalam list kecuali ada keyword dari startingcharacter
                if(!line.startsWith(startingCharacter)){
                    lines.add(line);
                }else{
                    found = true;
                }
            }
        }catch (IOException e){
            e.printStackTrace();
        }

        if(!found){
            System.out.println("Data not found");
            return;
        }

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file))){
            for(String printLine : lines){
                bw.write(printLine);
                bw.newLine();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
