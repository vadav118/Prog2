public class Main {
    

    public static void main(String[] args) {
        
        Laptop laptop = new Laptop("16 1000 3.2 6");
        Laptop laptop2 = new Laptop("64 2000 3.5 8");

        if (laptop.compare(laptop2) == 1) {
            System.out.println("A masodik laptop erosebb!\n");
        }
        else if (laptop.compare(laptop2) == -1) {
            System.out.println("Az elso laptop erosebb!\n");
        }
        else
        {
            System.out.println("A ket laptop ugyanolyan eros!\n");
        }

        if (laptop2.isHighEnd()) {
            System.out.println("Igen! High-End Laptop!\n");
        }
        else
        {
            System.out.println("Nem! Nem High-End Laptop!\n");
        }

        
        System.out.println(laptop);
    }
}
