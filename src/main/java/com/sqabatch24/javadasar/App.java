package com.sqabatch24.javadasar;

import java.util.ArrayList;

/**
 * Hello world!
 *
 */
public class App 
{

    /** public static void ifTanpaElse() {
        int umur = 30;
        if (umur >= 25) {
            System.out.println("Anda diterima");
        }

        System.out.println("Terima kasih");

    }

    public static void ifDenganElse() {
        int umur = 24;
        if (umur >= 25) {
            System.out.println("Anda diterima");
        }
        else {
            System.out.println("Coba kembali");
        }
        System.out.println("Terima kasih");
    }

    public static void elseIf() {
        int nilai = 70;
        if (nilai >= 85) {
            System.out.println("A");
        }
        else if (nilai >= 70) {
            System.out.println("B");
        }
        else if (nilai >= 55) {
            System.out.println("C");
        }
        else if (nilai >= 40) {
            System.out.println("D");
        }
        else {
            System.out.println("Ups!!!");
        }
    }

    public static boolean validateUsername(String username) {
        String usernameFromDB = "budiandika";
        return usernameFromDB.equals(username);
    }

    public static boolean validatePassword (String password) {
         String passwordFromDB = "p#ssw0rd67";
         return passwordFromDB.equals(password);
    }

    public static boolean validateRole (String role) {
        String roleFromDB = "admin";
        return roleFromDB.equals(role);
    }

    public static boolean isLoginValid(ArrayList<String> validate) {
        return validate.size() == 0;
    }

    public static void nestedIf() {
        String usernameFromUser = "budiandika";
        String passwordFromUser = "p#ssw0rd67";
        String roleFromUser = "staff";
        ArrayList<String> errorMessage = new ArrayList<String>();

        if (!validateUsername(usernameFromUser)) {
            errorMessage.add("Invalid username");
        }

        if (!validatePassword(passwordFromUser)) {
            errorMessage.add("Invalid password");
        }

        if (!validateRole(roleFromUser)) {
            errorMessage.add("Invalid role");
        }

        if (isLoginValid(errorMessage)) {
            System.out.println("Login Berhasil");
        }
        else {
            System.out.println(errorMessage);
            errorMessage.clear();
            ;
        }
    }

    public static void switcher() {
        int nilai = 2;
        switch (nilai) {
            case 1: 
                System.out.println("1");
                break;
            case 2:
                System.out.println("2");
                break;
            case 3:
                System.out.println("3");
                break;
            default:
                System.out.println("ups");
                break;
        }
    }
    **/
    public static boolean condition (int i) {
        int totalLoop = 5;
        return i <= totalLoop;
    }

    public static void main( String[] args )
    {
        for (int i = 0; condition(i); i++){
            System.out.print(i + " "); // 0 1 2 3 4 5
        }

        // ifTanpaElse();
        // ifDenganElse();
        // elseIf();
        // nestedIf();
        // switcher();  
    }
}
