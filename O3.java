import static javax.swing.JOptionPane.*;
import static java.lang.Integer.*;

public class O3 {
    public static void main(String[] args) {
        String tallTxt = showInputDialog("Verdi av n: ");
        int x = 0;
        int m = 1;
        for (int n = parseInt(tallTxt); x < n; x++) {
            m = m * (x + 1);

        }
        int n = parseInt(tallTxt);
        if (n < 0) {
            String svarTekst = "Denne verdien fungerer ikke. ";
            showMessageDialog(null, svarTekst);
        }
        else {
            String svarTekst = "Svaret er " + m;
            showMessageDialog(null, svarTekst);
        }
    }
}