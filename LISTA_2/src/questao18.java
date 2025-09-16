import java.util.Scanner;

public class questao18 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o valor do saque (múltiplo de 10): ");
        int saque = entrada.nextInt();

        if (saque % 10 != 0) {
            System.out.println("Valor inválido! O saque deve ser múltiplo de 10.");
        } else {
            int notas50 = saque / 50;
            saque %= 50;

            int notas20 = saque / 20;
            saque %= 20;

            int notas10 = saque / 10;
            saque %= 10;

            System.out.println("Notas entregues:");
            if (notas50 > 0) System.out.println(notas50 + " nota(s) de R$50");
            if (notas20 > 0) System.out.println(notas20 + " nota(s) de R$20");
            if (notas10 > 0) System.out.println(notas10 + " nota(s) de R$10");
        }

        entrada.close();
    }
}
