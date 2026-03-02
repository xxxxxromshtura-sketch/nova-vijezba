public class Auto extends Vozila {

    int vrata;


    public Auto(String marka, int vrata, double brzina) {
        super(marka, brzina);
      this.vrata = vrata;
    }
    public int getVrata() {
        return vrata;
    }
    public void setVrata(int vrata) {
        this.vrata = vrata;
    }
}
