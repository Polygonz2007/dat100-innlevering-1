import java.util.Scanner;

public class MyClass {
  public static void main(String args[]) {
    Scanner scan = new Scanner(System.in);
    
    for (int i = 0; i < 10; i++) {
        int poeng = -1;
        
        do {
            System.out.print("Skriv inn poeng for student " + i + "\nPoeng: ");
            poeng = scan.nextInt();
            
            if (poeng < 0 || poeng > 100) {
                System.out.println("Poeng må være mellom 0 og 100.");
                poeng = -1;
            }
        } while (poeng == -1);
        
        char karakter = poeng_til_karakter(poeng);
        System.out.println("Karakteren er " + karakter + "\n");   
    }
  }
  
  public static char poeng_til_karakter(int poeng) {
        if (poeng <= 39) {
            return 'F';
        } else if (poeng <= 49) {
            return 'E';
        } else if (poeng <= 59) {
            return 'D';
        } else if (poeng <= 79) {
            return 'C';
        } else if (poeng <= 89) {
            return 'B';
        } else {
            return 'A';
        }
  }
}
