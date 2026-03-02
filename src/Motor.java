public class Motor extends Vozila{

private String tip;


public Motor(String marka, String tip, double brzina) {
    super(marka, brzina);
    this.tip = tip;
}
public String getTip(){
    return tip;
}
public void setTip(String tip){
    this.tip = tip;
}
}
