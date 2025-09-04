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
       
        int[] prices = new int[10];
        int index = 0;
        int total = 0;

        while (index < prices.length) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Harga barang ke " + (index + 1) + " = ");
            int temp = scanner.nextInt();
            if (temp == 99) {
                break;
            }
            prices[index] = temp;
            index++;
        }

        for (int price: prices) {
            total =+ price;
        }

        System.out.println("Total: " + total);



    }
}

