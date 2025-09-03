package com.sqabatch24.javadasar;

import java.util.ArrayList;

/**
 * Hello world!
 *
 */
public class App 
{

    public static boolean condition (int i) {
        int totalLoop = 5;
        return i <= totalLoop;
    }

    public static void main( String[] args )
    {
        for (int i = 0; condition(i); i++){
            System.out.println("Jumlah i = " + i); // 0 1 2 3 4 5
            for (int j = 0; condition(j); j++) {
                System.out.println("\tJumlah j = " + j);
            }
            
        }
 
    }
}
