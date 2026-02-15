public class Test {
    public static void main(String[] args) {
    testStringSum();    
    }

    public static void testStringSum(){
        assert Szamjegyek.StringSum("1111") == 4;
        assert Szamjegyek.StringSum("") == 0;   
    }

}
