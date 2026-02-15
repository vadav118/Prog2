public class FizzBuzz {
    private int num;

    public FizzBuzz(int num){
        this.num=num;
    }

    public void start(){
        for (int i = 1; i <=num; i++) {
            StringBuilder sb= new StringBuilder();
            if(i%3==0){
                sb.append("Fizz");
            }

            if(i%5==0){
                sb.append("Buzz");
            }

            if(i%5!=0 && i%3!=0){
                sb.append(i);
            }
            System.out.println(sb.toString());
        }
    }
}