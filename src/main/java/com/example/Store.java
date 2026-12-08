package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Store {
    public static List<String> readContent(){
        try {
            return tryReadContent();
        } catch (FileNotFoundException e) {
            System.err.println("Hiba, a fájl nem található!");
            System.err.println(e.getMessage());
            return null;

        }

    }   
    private static List<String> tryReadContent() throws FileNotFoundException{
        List<String> tourList = new ArrayList<>();
        File file = new File("turak.txt");
        Scanner scanner = new Scanner(file, "utf-8");
        while (scanner.hasNext()) { 
            tourList.add(scanner.nextLine());
        }
        scanner.close();
        return tourList;
    }   
    public void writeTour(){}
    public void tryWriteTour(){}

}
