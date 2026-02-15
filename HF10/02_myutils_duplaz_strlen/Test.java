public class Test {
    public static void main(String[] args) {
        myUtilsTest();   
    }

    public static void myUtilsTest(){
        assert  MyUtils.duplaz(2) == 4;
        assert  MyUtils.duplaz(0) == 0;
        assert  MyUtils.strlen("azaz") == 4;
        assert  MyUtils.strlen("Mi az hogy ketto?") == 17;
    }
}
