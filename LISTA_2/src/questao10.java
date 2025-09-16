import java.util.Scanner;
import java.util.Locale;
public class questao10 {
    /**
     * @param args
     */
    public static void main(String[] args) {
           try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
                int numero_semana;
                System.out.println("informe um numero de 1 a 7");
                System.out.println("irei te mostrar qual dia da semana coresponde ao numero digotado:");
                numero_semana=entrada.nextInt();

                if (numero_semana == 1) {
                    System.out.println("Você digitou: "+numero_semana+", isso coreponde a Domingo");
                }else if (numero_semana == 2) {
                    System.out.println("Você digitou: "+numero_semana+", isso coreponde a Segunda");
                }else if (numero_semana == 3) {
                    System.out.println("Você digitou: "+numero_semana+", isso coreponde a Terça");
                }else if (numero_semana == 4) {
                    System.out.println("Você digitou: "+numero_semana+", isso coreponde a Quarta");
                }else if (numero_semana == 5) {
                    System.out.println("Você digitou: "+numero_semana+", isso coreponde a QUinta");
                }else if (numero_semana == 6) {
                    System.out.println("Você digitou: "+numero_semana+", isso coreponde a Sexta");
                }else{
                    System.out.println("Você digitou: "+numero_semana+", isso coreponde a Sabado");
                }





           }
    }
}
