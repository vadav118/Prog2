
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

class Utils {
    public static List<Integer> range(int max){
        List<Integer> nums = new ArrayList<Integer>();
        for (int i = 0; i < max; i++) {
            nums.add(i);
        }
        return nums;
    }

    public static List<Integer> range(int min,int max){
        List<Integer> nums = new ArrayList<Integer>();
        for (int i = min; i < max; i++) {
            nums.add(i);
        }
        return nums;
    }

    public static List<Integer> range(int min,int max,int steps){
        List<Integer> nums = new ArrayList<Integer>();
        for (int i = min; i < max; i+=steps) {
            nums.add(i);
        }
        return nums;
    }

    
}