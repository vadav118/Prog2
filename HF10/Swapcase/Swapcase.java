
import java.util.Scanner;



public class Swapcase {
    public static String swapcase(String s){
        StringBuilder fin= new StringBuilder();
        for (char c : s.toCharArray()){
            if(Character.isUpperCase(c)){
                fin.append(Character.toLowerCase(c));
            }
            else if(Character.isLowerCase(c)){
                fin.append(Character.toUpperCase(c));
            }
            else{
                fin.append(c);
            }
        }
        return fin.toString();
    }
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.err.println("Adj meg egy szoveget:");
        String s =scanner.nextLine();
        System.out.println(swapcase(s));
    }
}