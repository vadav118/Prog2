import java.util.List;

public class Test {
    public static void main(String[] args) {
        testPyUtils();
    }

    public static void testPyUtils(){
        assert PyUtils.range(0, 10, 2).equals(List.of(0,2,4,6,8)) ;
        assert PyUtils.range(2).equals(List.of(0,1));
        assert PyUtils.range(0, 5).equals(List.of(0,1,2,3,4));
        assert PyUtils.range(10, 4, 1).equals(List.of());
    }
}
