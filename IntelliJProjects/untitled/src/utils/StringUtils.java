package utils;

public class StringUtils {

    private StringUtils(){

    }

    public static String randomCase(String s){
        StringBuilder sb=new StringBuilder();

        for (char c : s.toCharArray()) {
            double r=Math.random();

            if(r<0.5){
                sb.append(Character.toLowerCase(c));
            }
            else{
                sb.append(Character.toUpperCase(c));
            }
        }

        return sb.toString();
    }
}