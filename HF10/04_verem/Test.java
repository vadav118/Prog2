import java.util.List;

public class Test {
    public static void main(String[] args) {
        testVerem();
    }

    public static void testVerem(){
        Verem v1 = new Verem(List.of(2,3,4));

        assert v1.size() == 3;
        assert v1.isEmpty() == false;

        v1.append(0);

        assert v1.size() == 4;

        v1.pop();
        v1.pop();

        assert v1.size() == 2;
        assert v1.toString().equals("[2, 3");
    }
}
