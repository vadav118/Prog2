
import java.util.List;
public class fajl2 {


    public static void main(String[] args) {
        
        List<String> szoveg = FileUtils.readLines("szoveg2.txt");

        int szorzas = 0;
        int result = 0;

        for (String s : szoveg) {
            
            int min = 10;
            int max = -1;

            
            for (char c : s.toCharArray()) {
                
                if (Character.isDigit(c)) {
                   
                    int szam = Character.getNumericValue(c);
                    
                    if (szam < min) {
                        min = szam;
                    }
                    
                    if (max < szam) {
                        max = szam;
                    }

                }

            }

             szorzas = min * max;

            int osszeg = 0;

             for (int i = min; i <= max; i++) {
                osszeg += i;
             }

             result += (szorzas + osszeg);


        }

        System.out.println("A szamok vegso osszege: " + result);

    }
    
}
