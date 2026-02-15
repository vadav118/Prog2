public class Diamond2 {
    public static void main(String[] args) {
        assert args.length==1 : "Adj meg egy argumentumot";

        for (char c : args[0].toCharArray()) {
            assert Character.isDigit(c) :"Adjon meg egy pozitiv egész szamot";
        }

        int num = Integer.valueOf(args[0]);

       assert num%2 != 0:"Paratlan számnak kell lennie";

        for (int i = 1; i <= num; i+=2) {
            int call= (num-i)/2;
            System.out.print(" ".repeat(call));
            System.out.println("*".repeat(i));
        }

        for (int i = num-2; i >0; i-=2) {
            int call= (num-i)/2;
            System.out.print(" ".repeat(call));
            System.out.println("*".repeat(i));
        }
    }
}
