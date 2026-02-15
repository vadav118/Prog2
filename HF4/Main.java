import java.util.List;


public class Main {
    public void printer(List<Integer> nums){
        for (int i = 0; i < nums.size(); i++) {
            System.out.println(nums.get(i));
        }
        System.out.println("");
    }
    public static void main(String[] args) {
        List<Integer> i1=Utils.range(4, 20, 2);
        List<Integer> i2=Utils.range(3,3);
        List<Integer> i3=Utils.range(10);

        System.out.println(i1);
        System.out.println(i2);
        System.out.println(i3);
    }
}