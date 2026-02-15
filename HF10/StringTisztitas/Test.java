public class Test {
    public static void main(String[] args) {
        testCleaner();
    }

    public static void testCleaner(){
        assert Cleaner.stringCleaner("199 .2 .3.44 \n: 6666").equals("199.2.3.44:6666");
    }
}
