import java.util.Scanner;
import java.util.Locale;
public class questao06 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            int idade;
            System.out.println("informe a sua idade: ");
            idade=entrada.nextInt();

                if (idade > 0 && idade < 12) {
                    System.out.println("Ainda é uma criança com :"+idade+" ANOS");                
                }else if (idade > 13 && idade <= 17) {
                    System.out.println("Você já é um adolecente: "+idade+" ANOS");
                }else if(idade >= 18 && idade <= 59){
                    System.out.println("Você é adulto: "+idade+" ANOS");
                }else{
                    System.out.println("Você é um idoso: "+idade+" ANOS");
                }
            
        }
    }
}
