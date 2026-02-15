import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String szereplo= args[0];
        String input="input.txt";
        List<Mese> mesek =new ArrayList<>();

        try (Scanner sc = new Scanner(new File(input))){
            while (sc.hasNextLine()) {
                String sor = sc.nextLine();
                String[] reszek =sor.split(":");
                String nev = reszek[0];
                List<String> szereplok=Arrays.asList(reszek[1].split(","));

                mesek.add(new Mese(nev, szereplok));

            }

            sc.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        List<Mese> talalatok = new ArrayList<>();

        for(Mese m: mesek){
            if(m.getSzereplok().contains(szereplo)){
                talalatok.add(m);
            }
        }

        Collections.sort(talalatok);

        for (Mese mese : talalatok) {
            System.out.println(mese);
        }

        try (PrintWriter writer = new PrintWriter(new File("output.txt"))){
            for (Mese mese : talalatok) {
                writer.printf("%s\n",mese.toString());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }
}
