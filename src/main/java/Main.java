import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj tekst:");
        String tekst = scanner.nextLine();

        StringBuilder wynik = new StringBuilder();

        for (char c : tekst.toCharArray()) {
            if (Character.isUpperCase(c)) {
                wynik.append(Character.toLowerCase(c));
            } else if (Character.isLowerCase(c)) {
                wynik.append(Character.toUpperCase(c));
            } else {
                wynik.append(c);
            }
        }

        System.out.println("Wynik: " + wynik);
    }
}
