package utils;

import java.util.Scanner;

public class ConsoleInput {
    private static Scanner sc=new Scanner(System.in);

    public ConsoleInput() {
    }

    public static Scanner getScanner(){
        return sc;
    }
}
