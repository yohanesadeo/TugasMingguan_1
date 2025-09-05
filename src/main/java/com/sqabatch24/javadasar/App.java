package com.sqabatch24.javadasar;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
       
        int[][] gameMap = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };

        String spawn = "";

        for (int baris = 0; baris < gameMap.length; baris++) {
            for (int kolom = 0; kolom < gameMap[baris].length; kolom++) {
                int cell = gameMap[baris][kolom];
                if (cell % 3 == 0) {
                    spawn += "\nX: " + baris + "," + "Y: " + kolom;
                    continue;
                }

                System.out.println("Safe => X: " + baris + "," + "Y: " + kolom + " " + cell);
            }
        }

        System.out.println("Spawn: " + spawn);
    }
}

