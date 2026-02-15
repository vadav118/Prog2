
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;



public class Tobb {
    public static List<Integer> tobbInt(){
        List<Integer> intek = new ArrayList<Integer>();
        for (int i = 0; i < 10; i++) {
            intek.add(i);
        }
        return intek;
    }

    
   
    public static void main(String[] args) {
        List<Integer> i=tobbInt();
        System.out.println(i);
    }
}