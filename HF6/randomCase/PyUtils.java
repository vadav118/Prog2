import java.util.Scanner;

class PyUtils {
    private PyUtils(){

    }

    public static String input(String s){
        Scanner scanner = new Scanner(System.in);
        System.out.print(s);
        return scanner.nextLine();
    }
}