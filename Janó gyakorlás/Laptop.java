public class Laptop {

    private int ram;
    private int storage;
    private proci processor;
    
    public Laptop(String s){

        String[] adatok = s.split(" ");
        this.ram = Integer.parseInt(adatok[0]);
        this.storage = Integer.parseInt(adatok[1]);
        this.processor = new proci(adatok[2] + " " + adatok[3]);


    }

    public double getOverallPerformance(){

        return this.processor.getPerformanceScore() * this.ram;

    }

    public boolean isHighEnd(){

        if (this.processor.isHighPerformance() && ram >= 16) {
            return true;
        }
        return false;
    }

    public int compare(Laptop masik){

        if (this.getOverallPerformance() > masik.getOverallPerformance()) {
            return 1;
        }
        else if (this.getOverallPerformance() < masik.getOverallPerformance()) {
            return -1;
        }
        else
        {
            return 0;
        }

    }


    @Override
    public String toString(){
        return String.format("""
                -Laptop specific:
                    -RAM: %d GB
                    -Storage: %d GB
                    -%s""",
                this.ram,
                this.storage,
                this.processor);
    }

}
