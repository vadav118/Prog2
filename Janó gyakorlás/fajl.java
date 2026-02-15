
import java.util.List;
public class fajl {


    public static void main(String[] args) {
        
        List<String> szoveg = FileUtils.readLines("szoveg.txt");

        int count = 0;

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

            count += min * 10 + max;
        }

        System.out.println("A szamok osszege: " + count);

    }
    
}
