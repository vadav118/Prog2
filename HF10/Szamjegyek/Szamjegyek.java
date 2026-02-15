public class Szamjegyek {
    public static int StringSum(String s){
        int sum=0;
        for (char c:s.toCharArray()) {
            sum+=Character.getNumericValue(c);
        }
        return sum;
    }
    public static void main(String[] args) {
        String s = "90146852";

        System.out.println(StringSum(s));
    }
}