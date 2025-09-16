import java.util.Scanner;
import java.util.Locale;
public class questao13 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            System.out.println("Informe a sua idade:");
            int idade=entrada.nextInt();

            String Mostra_idade = ( idade > 18 ) ? "Maior de Idade" : "Menor de Idade";

            System.out.println("Você é 13"+Mostra_idade);
        }
    }
}
