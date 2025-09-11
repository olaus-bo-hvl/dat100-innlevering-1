import java.util.Scanner;

public class Oppg_O1 {
    
    public static void main(String args[]) {
        
    Scanner in = new Scanner(System.in);
    
    System.out.print("Bruttoinntekt i kr: ");
    double inntekt = in.nextDouble();
    double skatt = 0.00;
    double trinn1;
    double trinn2;
    double trinn3;
    double trinn4;
    double trinn5;
    boolean sjekk = false;
    
    
    if (inntekt < 217401.00) {
        skatt = 0.00;
        sjekk = true;
    }
    else if (inntekt > 217401.00 && inntekt < 306050.00) {
        trinn1 = (inntekt - 217401.00) * 0.017;
        skatt = trinn1;
        sjekk = true;
    }
    else if (inntekt > 306050.00 && inntekt < 697150.00) {
        trinn1 = (306050.00 - 217401.00) * 0.017;
        trinn2 = (inntekt - 306050.00) * 0.04;
        skatt = trinn1 + trinn2;
        sjekk = true;
    }
    else if (inntekt > 697150.00 && inntekt < 942400.00) {
        trinn1 = (306050.00 - 217401.00) * 0.017;
        trinn2 = (697150.00 - 306050.00) * 0.04;
        trinn3 = (inntekt - 697150.00) * 0.137;
        skatt = trinn1 + trinn2 + trinn3;
        sjekk = true;
    }
    else if (inntekt > 942400.00 && inntekt < 1410750.00) {
        trinn1 = (306050.00 - 217401.00) * 0.017;
        trinn2 = (697150.00 - 306050.00) * 0.04;
        trinn3 = (942400.00 - 697150.00) * 0.137;
        trinn4 = (inntekt - 942400.00) * 0.167;
        skatt = trinn1 + trinn2 + trinn3 + trinn4;
        sjekk = true;
    }
    else if (inntekt > 942400.00 && inntekt < 1410750.00) {
        trinn1 = (306050.00 - 217401.00) * 0.017;
        trinn2 = (697150.00 - 306050.00) * 0.04;
        trinn3 = (942400.00 - 697150.00) * 0.137;
        trinn4 = (1410750.00 - 942400.00) * 0.167;
        trinn5 = (inntekt - 1410750.00) * 0.177;
        skatt = trinn1 + trinn2 + trinn3 + trinn4 + trinn5;
        sjekk = true;
    }
    else if (inntekt > 1410750.00) {
        trinn1 = (306050.00 - 217401.00) * 0.017;
        trinn2 = (697150.00 - 306050.00) * 0.04;
        trinn3 = (942400.00 - 697150.00) * 0.137;
        trinn4 = (1410750.00 - 942400.00) * 0.167;
        trinn5 = (inntekt - 1410750.00) * 0.177;
        skatt = trinn1 + trinn2 + trinn3 + trinn4 + trinn5;
        sjekk = true;
    }
    else {
        ;
    }
    
    if (sjekk == false)
        System.out.println("Det ble gitt en ugjyldig input. Prøv igjen, input skal bare inneholde et desimaltall.");
        else
        System.out.println("Trinnskatten blir da på: " + skatt + "kr");
    
    Scanner out;
    }
}
