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
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        int[] mapMusuh = new int[50]; 
        int jmlMusuh = 0;

        for (int baris = 0; baris < gameMap.length; baris++) {
            for (int kolom = 0; kolom < gameMap[baris].length; kolom++) {
                int cell = gameMap[baris][kolom];
                if (cell % 3 == 0) {
                    mapMusuh[jmlMusuh] = cell;
                    jmlMusuh++;
                }
                else {
                    System.out.println("Map yang sisa bagi 3 B = " + baris + " K = " + kolom + " Nilai map = " + cell);
                }
            }
        }

        System.out.println("\nIsi mapMusuh (kelipatan 3):");
            for (int i = 0; i < jmlMusuh; i++) {
            System.out.print(mapMusuh[i] + " ");
            }
    }
}

