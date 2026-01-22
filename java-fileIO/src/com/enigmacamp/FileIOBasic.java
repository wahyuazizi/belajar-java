package com.enigmacamp;

import java.io.*;

public class FileIOBasic {
    public static void main(String[] args) {


        try {
//            FILE OUTPUT STREAM
//            FileOutputStream fos = new FileOutputStream("nama.txt");
////            fos.write(119);
////            fos.write(97);
////            fos.write(104);
////            fos.write(121);
////            fos.write(117);
//
//            String text = "Wahyu Azizi";
//            fos.write(text.getBytes());
//            fos.close();

//            FILE INPUT STREAM
//            FileInputStream fis = new FileInputStream("nama.txt");
//            int data;
//            while((data = fis.read()) != -1){
//                System.out.print((char)data);
//            }
//            fis.close();

//            FILE WRITE
//            FileWriter fw = new FileWriter("char_input.txt");
//            fw.write("Hello Zee");
//            fw.close();

//            FILE READER
//            FileReader fr = new FileReader("char_input.txt");
//            int data;
//            while((data = fr.read()) != -1){
//                System.out.print((char)data);
//            }
//            fr.close();

//            BUFFERED WRITER
//            BufferedWriter bw = new BufferedWriter(new FileWriter("buffered_input.txt"));
//            bw.write("Hello");
//            bw.newLine();
//            bw.write("Ini dibuat menggunakan buffered reader");
//            bw.close();

//            BUFFERED READER
            BufferedReader br = new BufferedReader(new FileReader("buffered_input.txt"));
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
            br.close();

        }catch (IOException e){
            System.out.println(e.getMessage());
        }

//        TRY WITH RESOURCE bisa tanpa close...
        try(BufferedReader br = new BufferedReader(new FileReader("buffered_input.txt"));){
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}