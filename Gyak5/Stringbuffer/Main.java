
/*1234567891011121314151617181920*/
public class Main {
    public static void main(String[] args) {
        //v1
        /*String s="";

        for (int i = 1; i <= 20; i++) {
            s+= String.valueOf(i);
        }

        System.out.println(s);
        */

        //v2

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 20; i++) {
            sb.append(i);
        }
        String result =sb.toString();
        System.err.println(result);
    }
}