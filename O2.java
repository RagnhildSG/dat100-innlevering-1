import static javax.swing.JOptionPane.*;
import static java.lang.Double.*;


public class O2 {
    public static void main(String[] args) {


        int loop;
       for(loop = 1; loop < 11; loop++) {
            String scoreTxt = showInputDialog("Poeng: ");
            double poeng = parseDouble(scoreTxt);
            if (poeng >= 0 && poeng <= 39) {
                String svarTekst = "Du har fått karakter F";
                showMessageDialog(null, svarTekst);
            } else if (poeng >= 40 && poeng <= 49) {
                String svarTekst = "Du har fått karakter E";
                showMessageDialog(null, svarTekst);
            } else if (poeng >= 50 && poeng <= 59) {
                String svarTekst = "Du har fått karakter D";
                showMessageDialog(null, svarTekst);
            } else if (poeng >= 60 && poeng <= 79) {
                String svarTekst = "Du har fått karakter C";
                showMessageDialog(null, svarTekst);
            } else if (poeng >= 80 && poeng <= 89) {
                String svarTekst = "Du har fått karakter B";
                showMessageDialog(null, svarTekst);
            } else if (poeng >= 90 && poeng <= 100) {
                String svarTekst = "Du har fått karakter A";
                showMessageDialog(null, svarTekst);
            } else {
                String svarTekst = "Hvem prøver du å lure?";
                showMessageDialog(null, svarTekst);
            }
        }
    }

}
