public abstract class Vozila implements Ubrzanje{
 private String marka;
    private double brzina;
 public Vozila(String marka, double brzina){
     this.marka=marka;
     this.brzina=brzina;
 }
public String getMarka() {
     return marka;
}
public void setMarka(String marka) {
     this.marka = marka;
}
public double getBrzina() {
     return brzina;
}
public void setBrzina(double brzina) {
     this.brzina = brzina;
}
public String ispisiPodatke (){
     return ("Vozilo marke: " + marka + " ide brzinom: " + brzina );
}
@Override
    public void ubrzaj(double ubrzanje){
        this.brzina = this.brzina + ubrzanje;}


    }
