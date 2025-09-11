import java.util.Scanner;

public class Oppg_O3 {
    
    public static void main(String args[]) {
        
        Scanner in = new Scanner(System.in);
        
        int i = 1;
        int fakultet = 1;
        
        System.out.print("Skriv et tall over 0: ");
        int f = in.nextInt();
        
        for (i = 1; i <= f; i++) {
            fakultet = fakultet * i;
        }
        
        System.out.println(f + "! (fakultet) er: " + fakultet);
            
        
        
        
        
        
        
    }
}