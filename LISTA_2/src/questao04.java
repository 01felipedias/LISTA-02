import java.util.Scanner;
import java.util.Locale;
public class questao04 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            double n1, n2, n3, n4, md=0;
            System.out.println("informe a primeira nota: ");
            n1=entrada.nextDouble();
            System.out.println("informe a segunda nota: ");
            n2=entrada.nextDouble();
            System.out.println("informe a terceira nota: ");
            n3=entrada.nextDouble();
            System.out.println("informe a quarta nota: ");
            n4=entrada.nextDouble();
            md=(n1+n2+n3+n4)/4;
            if (md >= 6 ) {
                System.out.println("Aprovado com a media: "+md);
            }else{
                System.out.println("Reprovado com a media: "+md);
            }
            
        }
    }
}
