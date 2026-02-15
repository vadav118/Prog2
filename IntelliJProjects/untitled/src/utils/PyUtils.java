package utils;

import java.util.Scanner;
public class PyUtils {
    private PyUtils(){

    }

    public static String input(String s){
        Scanner scanner = new Scanner(System.in);
        System.out.print(s);
        return scanner.nextLine();
    }
}
