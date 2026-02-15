
import java.util.Scanner;

public class Negyzet {
    public  static int get_kerulet(int a, int  b){
        return  2*(a+b);
    }
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        System.out.println("Add meg az a oldalt:");
        int a=scanner.nextInt();
        System.out.println("Add meg a b oldalt:");
        int b=scanner.nextInt();

        int kerulet=get_kerulet(a, b);
        System.out.println("Kerület: "+kerulet);
    }
}