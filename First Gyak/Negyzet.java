public class Negyzet{
    public static void main(String[] args) {
        int sumOfsqrt=0;
        int sqrtofsum=0;
        for (int i = 1; i <= 100; i++) {
            sumOfsqrt+=Math.pow(i, 2);
            sqrtofsum+=i;
        }
        System.err.println(Math.pow(sqrtofsum, 2)-sumOfsqrt);
    }
}