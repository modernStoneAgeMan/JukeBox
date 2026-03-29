package org.jukebox;

import java.util.Scanner;

public class ConsoleUI {

    public static ConsoleUI instance ;


    private Scanner scanner;

    private ConsoleUI(){
        scanner = new Scanner(System.in);
    }



    static ConsoleUI getInstance(){
        if (instance ==null){
            instance = new ConsoleUI();
        }
        return instance;
    }

    public String promptInput(){
        return scanner.nextLine();
    }

//    public Song promptSong(){
//        String input = scanner.nextLine();
//        String[] parts = input.split(",");
//        return new Song(parts[0].trim(),parts[1].trim(),
//                parts[2].trim(),parts[3].trim(),
//                Double.parseDouble(parts[4].trim()),
//                Integer.parseInt(parts[5].trim()));
//    }

    public void print(String message){
        System.out.println(message);
    }
}
