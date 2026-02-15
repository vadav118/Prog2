import java.util.List;

public class fajl3 {
    
    public static void main(String[] args) {
        

            List<String> szoveg = FileUtils.readLines("szoveg3.txt");

           
            int kulonbseg = 0;

        for (String s : szoveg) {
            
            int paros = 0;
            int paratlan = 0;

            for (char c : s.toCharArray()) {
                
                

                if (Character.isDigit(c)) {
                    
                    int szam = Character.getNumericValue(c);

                    if (szam % 2 == 0) {
                        paros += szam;
                    }
                    else
                    {
                        paratlan += szam;
                    }

                }
            }
            kulonbseg += (paros - paratlan);

        }
            
        System.out.println("A paros szamokbol kivonva a paratlanokat ennyit kapunk: " + kulonbseg);


    }


}
