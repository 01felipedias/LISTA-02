import java.util.Scanner;
import java.util.Locale;
public class questao03 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            int numero;
            System.out.println("informe um numero: ");
            numero=entrada.nextInt();

            if (numero % 2 == 0) {
                System.out.println("o numero, "+numero+", que vc digitou é par:");                
            }else{
                System.out.println("o numero, "+numero+", que vc digitou é impar:"); 
            }   
        }
    }
}
