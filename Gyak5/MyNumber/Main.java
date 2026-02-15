class MyNumber{
    private int num;
    public MyNumber(int num){
        this.num=num;
    }


    public MyNumber add(int num){
        this.num+=num;
        return this;
    }

    public MyNumber multiply(int num){
        this.num*=num;
        return this;
    }

    public int value(){
        return this.num;
    }
}
public class Main{
    public static void main(String[] args) {
        MyNumber n =new MyNumber(12);

        System.err.println(n.add(-12).value());
    }
}