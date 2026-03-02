import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Auto auto = new Auto("Twingo", 2, 5);
        Motor motor = new Motor ("Aprilia",  "RXS 50",  6);

        System.out.println("Vozilo marke: " + auto.getMarka() + " ide brzinom: " + auto.getBrzina() + " Broj vrata: " + auto.getVrata());
        System.out.println("Vozilo marke: " + motor.getMarka() + " ide brzinom: " + motor.getBrzina() + " Tip motora: " + motor.getTip());
    }
}
