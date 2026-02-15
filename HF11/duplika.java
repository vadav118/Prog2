import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class duplika {
    public static void main(String[] args) {
    List<Integer> szamok= new ArrayList<>(List.of(5, 2, 3, 5, 1, 4, -200, 5, 1, 3, 2, 2, 5));
    Set<Integer> egyediszamok = new HashSet<>(szamok);
    List<Integer> rendezett= new ArrayList<>(egyediszamok);
    
    Collections.sort(rendezett);
    System.out.println(rendezett);
    }
}