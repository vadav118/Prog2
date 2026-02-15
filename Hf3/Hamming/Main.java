
public class Main {
    public static void main(String[] args) {
        Hamming hamming =new Hamming("toned","toned");
        System.out.println(hamming.getHammingLen());
        Hamming hamming1 =new Hamming("toned","stones");
        System.out.println(hamming1.getHammingLen());
        Hamming hamming2 =new Hamming("toned","roses");
        System.out.println(hamming2.getHammingLen());
        //System.out.println(Hammingv2.getHammingLength("toned", "roses"));
    }
}