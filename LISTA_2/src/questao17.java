import java.util.Scanner;

public class questao17 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o lado A: ");
        int a = entrada.nextInt();
        System.out.print("Digite o lado B: ");
        int b = entrada.nextInt();
        System.out.print("Digite o lado C: ");
        int c = entrada.nextInt();

        if (a == b && b == c) {
            System.out.println("Triângulo Equilátero (3 lados iguais).");
        } else if (a == b || a == c || b == c) {
            System.out.println("Triângulo Isósceles (2 lados iguais).");
        } else {
            System.out.println("Triângulo Escaleno (3 lados diferentes).");
        }

        entrada.close();
    }
}
