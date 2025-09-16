import java.util.Locale;
import java.util.Scanner;

public class questao14 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
          
            System.out.println("Informe sua primeira nota: ");
            double n1=entrada.nextDouble();
            System.out.println("informe a dua segunda nota: ");
            double n2=entrada.nextDouble();

            String mostrar_media = ((n1+n2) / 2 > 6) ? "APROVADO" : "REPROVADO";

            System.out.println("você foi "+mostrar_media);
        }
    }
}