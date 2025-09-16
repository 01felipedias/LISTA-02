import java.util.Scanner;
import java.util.Locale;
public class questao02 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            double temperatura_atual;
            System.out.println("Informe a temperatura atual: ");
            temperatura_atual=entrada.nextDouble();
            if (temperatura_atual > 30) {
                System.out.println("Está calor hoje: ");
                
            }else{
                System.out.println("temperatura está normal: ");
            }
        }    
    }   
}
