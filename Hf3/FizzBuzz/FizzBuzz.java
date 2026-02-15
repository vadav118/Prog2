class FizzBuzz {
    private int max;

    public FizzBuzz(int max){
        this.max=max;
    }

    public void start(){
        for (int i = 1; i <= this.max; i++) {
            System.out.println(calculator(i));
        }
    }

    private String calculator(int i){
        String s1="";
        if(i%3==0){
            s1+="fizz";
        }
        if(i%5==0){
            s1+="buzz";
        }

        if (i%3!=0 && i%5!=0) {
            s1+=i;
        }

        return s1;
    }
}