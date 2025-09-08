package com.sqabatch24.javadasar;

import java.util.ArrayList;
import java.util.Scanner;

public class App 
{
    public static void main( String[] args ) {
        /* User user_1 = new User();
        User user_2 = new User();
        User user_3 = new User();

        user_1.nama = "Budi";
        user_2.nama = "Andika";
        user_3.nama = "Sintia";

        user_1.cetakNama();
        user_2.cetakNama();
        user_3.cetakNama(); */

        Kendaraan motor = new Kendaraan();
        motor.setMerek("Honda");
        motor.setNopol("B 12345 ABC");
        motor.setHarga(8_000_000);

        String merek = motor.getMerek();
        String nopol = motor.getNopol();
        int harga = motor.getHarga();

        System.out.println("Merek : " + merek);
        System.out.println("Nopol : " + nopol);
        System.out.println("Harga : " + harga);

        User user = new User();
        user.cetak();
    }
}

