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
        int[] nilai = {
            1,  //0
            2,  //1
            3,  //2
            4,  //3
            5,  //4
            6,  //5
            7,  //6
            8,  //7
            9,  //8
            10, //9
            11, //10
            12  //11
        };
        
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Nilai ke " + (i + 1) + " adalah = " + nilai[i]);
        }

        String[] daftarBelanja = {
            "Pepsodent",
            "Lifeboy",
            "Lada bubuk",
            "Bawang putih",
            "Rinso"
        };

        for (String barang: daftarBelanja) {
            System.out.println(barang);
        }

        Scanner sn = new Scanner(System.in);

        System.out.print("Masukkan jumlah barang: ");
        int jumlah = sn.nextInt();

        int tampungan[] = new int[jumlah];

        for(int i = 0; i < tampungan.length; i++) {
            System.out.print("Masukkan price barang ke " + (i + 1) + " = ");
            tampungan[i] = sn.nextInt();
            if (tampungan[i] == 99) {
                System.out.println("Exit");
                break;
                }
            }
        
        for(int j = 0; j < tampungan.length; j++) {
            System.out.println("Price barang ke " + (j + 1) + " = " + tampungan[j]);
            }
        
    }

}

