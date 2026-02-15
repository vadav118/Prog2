import java.util.List;

public class Mese implements Comparable<Mese>{
    private String nev;
    private List<String> szereplok;
  
    public Mese(String nev,List<String> szereplok){
        this.nev=nev;
        this.szereplok=szereplok;
    }

    public String getNev(){
        return nev;
    }
    
    public List<String> getSzereplok(){
        return szereplok;
    }

    @Override
    public String toString(){
        return nev+" szereplok szama: "+szereplok.size();
    }

    @Override
    public int compareTo(Mese o) {
        if(this.szereplok.size()  == o.szereplok.size()){
            return this.nev.compareTo(o.nev);
        }
        else{
            return (-1)*Integer.compare(this.szereplok.size(), o.szereplok.size());
        }
    }

}