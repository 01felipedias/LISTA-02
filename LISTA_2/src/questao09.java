import java.util.Scanner;
import java.util.Locale;
public class questao09 {
    public static void main(String[] args) {
        try(Scanner entrada=new Scanner(System.in).useLocale(Locale.US)){
            int opcao;
            System.out.println("SELECIONE UMA DAS OPÇÔES ABAIXO: ");
            System.out.println("=================================");
            System.out.println("1- ====== CADASTAR =======");
            System.out.println("2- ===== LISTAR USUARIO ====");
            System.out.println("3- ==== EXCLUIRI USUARIO ====");
            System.out.println("0- ======== SAIR ==========");
            opcao = entrada.nextInt();
        switch (opcao) {
            case 1:
                System.out.println("Usuario cadastrado com sucesso:");
                break;
            case 2:
                System.out.println("Usuario Listado com sucesso:");
                break;
            case 3:
                System.out.println("Usuario excluido com sucesso:");
                break;
            case 0:
                System.out.println("Saindo do sistema:");
                break;
        
            default:
                System.out.println("opção invalida tente novamente:");
                break;
        }
           
        }
    }
}
