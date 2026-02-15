import java.util.ArrayList;
import java.util.List;

class Verem{
    private List<Integer> data=new ArrayList<>();

    public Verem(){

    }

    public void betesz(int value){
        this.data.add(value);
    }

    @Override
    public String toString(){
        String result = this.data.toString();
        result=result.replace("]", "").replace(",", "");
        return result;
    }
}
public class Main {
    public static void main(String[] args) {
        Verem verem=new Verem();
    }
}