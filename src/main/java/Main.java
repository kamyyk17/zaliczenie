import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Podaj początek zakresu: ");
        int poczatek = scanner.nextInt();

        System.out.print("Podaj koniec zakresu: ");
        int koniec = scanner.nextInt();

        boolean first = true; 

        
        for (int i = poczatek; i <= koniec; i++) {
            if (i % 2 != 0) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(i);
                first = false;
            }
        }

        scanner.close();
    }
}