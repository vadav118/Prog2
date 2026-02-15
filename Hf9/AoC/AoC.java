import java.util.List;

public class AoC {
    public static void main(String[] args) {
        List<Integer> digits = FileUtils.readFirstLineAsListOfDigits("input.txt");

        int sum=0;

        for (int i = 0; i < digits.size(); i++) {
            if (i==digits.size()-1) {
                sum += digits.get(i)==digits.get(0)? digits.get(i): 0;
            }

            else{
                sum += digits.get(i)==digits.get(i+1)? digits.get(i): 0;
            }
            
        }
        System.out.println(sum);
    }
}
