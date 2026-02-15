public class Auto {

    private String marka;
    private String modell;
    private int evjarat;
    private double fogyasztas;
    private int tankkapacitas;


    public Auto(String marka, String modell, int evjarat, double fogyasztas, int tankkapacitas){
        this.marka = marka;
        this.modell = modell;
        this.evjarat = evjarat;
        this.fogyasztas = fogyasztas / 100;
        this.tankkapacitas = tankkapacitas;
    }


    public double tavolsag(int i){
        return  i * this.fogyasztas;
    }

    public double maximalistavolsag(){
        return (this.tankkapacitas / this.fogyasztas);
    }

    public void megjelenit(){
        System.out.println(this.marka + this.modell + this.evjarat + this.fogyasztas + this.tankkapacitas);
    }
    

    @Override
    public String toString(){
        return String.format("""
                -Auto adatai:
                    -Marka: %s
                    -Modell: %s
                    -Evjarat: %d
                    -Fogyasztas: %f
                    -Tankkapacitas: %d""",
                    this.marka,
                    this.modell,
                    this.evjarat,
                    this.fogyasztas,
                    this.tankkapacitas);
    }

}
