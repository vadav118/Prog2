
import java.util.Scanner;

class Teglalap{
    public int a;
    public int b;

    public int getKerulet(){
        return 2*(a+b);
    }
    public int getTerulet(){
        return a*b;
    }

}

public class teglal {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        Teglalap t1 =new Teglalap();

        System.out.print("a: ");
        t1.a=scanner.nextInt();
        System.out.print("b: ");
        t1.b=scanner.nextInt();

        System.out.println("");
        System.out.println(t1.getKerulet());
        System.out.println(t1.getTerulet());
    }
}
