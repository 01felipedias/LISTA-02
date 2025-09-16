import java.util.Scanner;
import java.util.Locale;
public class questao12 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            int numero;
            System.out.println("Informe Um numero interiro:");
            numero=entrada.nextInt();

            String resultado = (numero >= 0) ? "Positivo " : "Negativo";
            
            System.out.println("o numero: "+numero+" é "+resultado);
        }
        
    }
}
