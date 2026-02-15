public class Diamond1{
    public static void main(String[] args) {
        if (args.length!=1) {
            System.out.println("Adjon meg pontosan 1 argumentumot!");
            System.exit(1);
        }

        for (char c : args[0].toCharArray()) {
            if (!Character.isDigit(c)) {
                System.out.println("Adj meg egy pozitiv egesz szamot!");
                System.exit(2);
            }
        }

        int num = Integer.valueOf(args[0]);

        if (num%2==0) {
            System.out.println("Adjon meg egy páratlan számot!");
            System.exit(3);
        }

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