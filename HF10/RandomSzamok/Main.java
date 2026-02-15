import java.util.List;

public class Main {
    public static void main(String[] args) {
        int randL = RandUtils.choice(List.of(10,20,30,40,50,60));
        System.out.println(randL);
    }
}
