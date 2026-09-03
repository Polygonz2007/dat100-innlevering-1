import java.util.Scanner;

public class Main {
    public static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Bruttolønn: ");
        
        int brutto = input.nextInt();
        double skatt = 0;
        
        if (brutto >= 226101 && brutto <= 318300) { skatt = brutto * 0.017; }
        else if (brutto >= 318301 && brutto <= 725050) { skatt = brutto * 0.04; }
        else if (brutto >= 725051 && brutto <= 980100) { skatt = brutto * 0.137; }
        else if (brutto >= 980101 && brutto <= 1467200) { skatt = brutto * 0.168; }
        else { skatt = brutto * 0.178; }
        
        System.out.println("Din trinnskatt er " + (int)skatt + " kr.");
    }
}
