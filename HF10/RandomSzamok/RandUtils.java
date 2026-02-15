import java.security.PublicKey;
import java.util.List;
import java.util.Random;

class RandUtils {
    private RandUtils(){

    }

    public static final Random r = new Random();

    public static int randInt(int also, int felso){
        int intervallum = felso-also+1;
        int veletlen = r.nextInt(intervallum);
        return also + veletlen;
    }

    public static int randRange(int also, int felso){
        int intervallum = felso-also;
        int veletlen = r.nextInt(intervallum);
        return also + veletlen;
    }

    public static int choice(List<Integer> numbers){

        return numbers.get(RandUtils.randInt(0, numbers.size()-1));
    }

}