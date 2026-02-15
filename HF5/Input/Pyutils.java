
import java.util.Scanner;

public class Pyutils {
    private Pyutils(){

    }

    public static String input(){
        Scanner scanner =new Scanner(System.in);
        return scanner.nextLine();
    }

    public static String input(String s){
        System.out.println(s);
        return input();
    }
}