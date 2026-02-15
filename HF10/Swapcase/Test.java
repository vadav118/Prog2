public class Test {
    public static void main(String[] args) {
        testSwapcase();
    }

    public static void testSwapcase(){
        assert Swapcase.swapcase("HeLLo").equals("hEllO");
    }
}
