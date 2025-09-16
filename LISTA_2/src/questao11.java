import java.util.Scanner;
import java.util.Locale;
public class questao11 {
    public static void main(String[] args) {
          try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
                char caracter_qualquer;
                System.out.println("Digite vogais:");
                caracter_qualquer=entrada.next().charAt(0000);
                switch (caracter_qualquer) {
                    case 'A':
                    case 'a':
                        System.out.println("Digitou a Vogal (A)");
                        break;
                    case 'E':
                    case 'e':
                        System.out.println("Digitou a Vogal (E)");
                        break;
                    case 'I':
                    case 'i':
                        System.out.println("Digitou a Vogal (I)");
                        break;
                    case 'O':
                    case 'o':
                        System.out.println("Digitou a Vogal (O)");
                        break;
                    case 'U':
                    case 'u':
                        System.out.println("Digitou a Vogal (U)");
                        break;
                    default:
                        System.out.println("Você Não digitou uma vogal,("+caracter_qualquer+") é uma consoante");
                        break;
                }
          }
    }
}
