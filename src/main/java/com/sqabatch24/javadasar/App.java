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

    public static void main( String[] args ) {
        // BREAK
        int todo = 0;
        int task = 10;
        while (todo < task) {
            System.out.println(todo);
            todo++;  
            if (todo == 6){
                break;
            }  
        }

        System.out.println("====================================");

        int myTodo = 1;
        int allTask = 20;

        while (myTodo < allTask) {
            myTodo++;
            if (myTodo % 2 == 0){
                continue;
            }
            else {
                System.out.println(myTodo);
            }
        }

    }
}
