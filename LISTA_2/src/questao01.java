import java.util.Scanner;
import java.util.Locale;
public class questao01 {
    /**
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            int idade;
            System.out.println("informe sua idade: ");
            idade=entrada.nextInt();

            if (idade >= 18)
                System.out.println("vc é maior de idade: ");
            else
                System.out.println("vc é menor de idade: ");
        }
        
    }
}