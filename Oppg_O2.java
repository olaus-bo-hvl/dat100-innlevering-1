import java.util.Scanner;

public class Oppg_O2 {
    
    public static void main(String args[]) {
        
        String karakter = null;
        int i = 0;
        
        Scanner in = new Scanner(System.in);
        
        
        
        for (i = 1; i < 11; i++) {
            
            boolean sjekk = false;
            
            System.out.print("Skriv poengsummen til student " + i + ": ");
            int poeng = in.nextInt();
        
            if (poeng < 101 && poeng >= 90) {
                karakter = "A";
                sjekk = true;
            } 
            else if (poeng < 90 && poeng >= 80) {
                karakter = "B";
                sjekk = true;
            }
            else if (poeng < 80 && poeng >= 60) {
                karakter = "C";
                sjekk = true;
            }
            else if (poeng < 60 && poeng >= 50) {
                karakter = "D";
                sjekk = true;
            }
            else if (poeng < 50 && poeng >= 40) {
                karakter = "E";
                sjekk = true;
            }
            else if (poeng < 40 && poeng >= 0) {
                karakter = "F";
                sjekk = true;
            }
            else {
            }
        
            if (sjekk == true) {
                System.out.println("Student " + i + " fikk karakteren: " + karakter);
            }
                else {
                    System.out.println("Student " + i + " har en ugjyldig poengsum");
                    i = i-1;
                }
        }
    }
}

