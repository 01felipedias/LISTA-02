import java.util.Scanner;
import java.util.Locale;
public class questao07 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            double nota;
            System.out.println("Informe uma nota de 0 a 10: ");
            nota=entrada.nextDouble();
            
            if (nota >=9 && nota <=10) {
              System.out.println("Conceito A");  
            }else if (nota >= 7) {
              System.out.println("Conceito B"); 
            }else if (nota >= 5) {
               System.out.println("Conceito C");   
            }else if (nota >=3 ) {
               System.out.println("Conceito D");  
            }else if (nota < 3) {
               System.out.println("Conceito E");   
            } else {
                System.out.println("Nota invalida, digite uma nota entre 0 e 10");
            }
            entrada.close();
        }
    }
}
