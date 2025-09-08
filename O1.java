import static javax.swing.JOptionPane.*;
import static java.lang.Double.*;

public class O1 {
    public static void main(String[] args) {
        String lønnTxt = showInputDialog("Lønn: ");
        double lønn = parseDouble(lønnTxt);
        
        double maxT0 = 0;
        double maxT1 = 1507.05;
        double maxT2 = 15644;
        double maxT3 = 33599.25;
        double maxT4 = 78214.45;


        if (lønn >= 0 && lønn < 217400){
            int trinn0 = 0;
            double svar = 0;
            String svarTekst = "Trinn 0 " + "Total trinnskatt: " + svar + "kr";
            showMessageDialog(null, svarTekst);
        }

        else if (lønn >= 217401 && lønn <= 306050){
            double trinn1 = 0.017;
            double svar = maxT0 + (lønn - 217400)*trinn1;
            String svarTekst = "Trinn 1 " + "Total trinnskatt: " + svar + "kr";
            showMessageDialog(null, svarTekst);
        }

        else if (lønn >= 306051 && lønn <= 697150) {
            double trinn2 = 0.04;
            double svar = maxT0 + maxT1+ (lønn - 306050)*trinn2;
            String svarTekst = "Trinn 2 " + "Total trinnskatt: " + svar + "kr";
            showMessageDialog(null, svarTekst);   }

        else if (lønn >= 697151 && lønn <= 942400) {
           double trinn3 = 0.137;
            double svar = maxT0 + maxT1+ maxT2 + (lønn - 697150)*trinn3;
            String svarTekst = "Trinn 3 " + "Total trinnskatt: " + svar + "kr";
            showMessageDialog(null, svarTekst);
       }

        else if (lønn >= 942401 && lønn <= 1410750) {
            double trinn4 = 0.167;
            double svar = maxT0 + maxT1+ maxT2 + maxT3 + (lønn - 942400)*trinn4;
            String svarTekst = "Trinn 4 " + "Total trinnskatt: " + svar + "kr";
            showMessageDialog(null, svarTekst);
        }

        else if (lønn >= 1410751)          {
            double trinn5 = 0.177;
            double svar = maxT0 + maxT1+ maxT2 + maxT3 + maxT4 + (lønn - 1410750)*trinn5;
            String svarTekst = "Trinn 5 " + "Total trinnskatt: " + svar + "kr";
            showMessageDialog(null, svarTekst);
        }

        else   {
        String svarTekst = "Det er ikkje lov å lyge om inntekten sin til skatteetaten!";
        showMessageDialog(null, svarTekst); }
    }

}