import java.util.Scanner;
import java.util.Locale;

public class questao16 {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in).useLocale(Locale.US)) {
            System.out.print("Digite o valor da compra: R$ ");
            double valor = entrada.nextDouble();

            double valorFinal = (valor > 100) ? valor * 0.9 : valor; // aplica 10% se > 100

            System.out.println("Valor final da compra: R$ " + valorFinal);
        }
    }
}
