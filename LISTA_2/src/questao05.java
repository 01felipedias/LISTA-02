import java.util.Scanner;
import java.util.Locale;
public class questao05 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            double n1, n2;
            System.out.println("informe o primeiro numero: ");
            n1=entrada.nextDouble();
             System.out.println("informe o segundo numero: ");
            n2=entrada.nextDouble();
            
            if (n1>n2) {
                System.out.println("numero,"+n1+",maior que o:"+n2);   
            }else{
                System.out.println("numero,"+n2+",maior que o:"+n1); 
            }
        }
    }
}
