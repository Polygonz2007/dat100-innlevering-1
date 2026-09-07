import java.util.Scanner;

public class MyClass {
  public static void main(String args[]) {
    Scanner scan = new Scanner(System.in);
    
    int n = 0;
    
    do {
        System.out.print("Skriv inn din verdi for n\nn: ");
        n = scan.nextInt();
        
        if (n < 0)
            n = 0;
            System.out.println("n må være større enn 0.\n");
    } while (n == 0);
    
    int sum = n;
    for (int i = n - 1; i > 0; i--) {
        sum *= i;
    }
    
    System.out.println(n + "! = " + sum);
  }
}
