import java.util.Scanner;
import java.util.Locale;
public class questao08 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            double numero1, numero2, numero3;
            System.out.println("Informe o primeiro numero: ");
            numero1=entrada.nextDouble();
            System.out.println("Informe o segundo numero: ");
            numero2=entrada.nextDouble();
            System.out.println("Informe o terceiro numero: ");
            numero3=entrada.nextDouble();

            if (numero1 > numero2 && numero1 >numero3) {
                System.out.println("o numero: "+numero1+" é o maior numero");                
            }else if (numero2 > numero1 && numero2 > numero3) {
                System.out.println("o numero: "+numero2+" é o maior numero"); 
            }else{
                System.out.println("o numero: "+numero3+" é o maior numero"); 
            }
        }
    }
}
