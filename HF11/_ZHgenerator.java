import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class _ZHgenerator {

    public static Random r =new Random();

    public static void main(String[] args) {
        final int rows=5;
        final int columns=5;

        try {
            PrintWriter writer = new PrintWriter("output.txt",StandardCharsets.UTF_8);

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    writer.print(Character.toString(r.nextInt(97,100))+r.nextInt(0,10));

                    if(j<columns-1){
                       writer.print(" "); 
                    }
                }
                writer.print("\n");
            }

            writer.close();
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}
