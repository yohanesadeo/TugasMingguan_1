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
        int y = 10;
        do {
            System.out.println(y);
        } while (y < 5);

    }
}
