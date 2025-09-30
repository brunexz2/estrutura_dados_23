import java.util.Scanner;


enum NivelAcesso {
    ADMIN,
    USUARIO,
    CONVIDADO,
    DV
}

public class Atv2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("Escolha o nível de acesso:");
        System.out.println("1 - ADMIN");
        System.out.println("2 - USUARIO");
        System.out.println("3 - CONVIDADO");
        System.out.println("4 - DV");
        
        System.out.print("Digite o número correspondente: ");

        int opcao = scanner.nextInt(); 

        try {
            
            NivelAcesso nivel;

            
            switch (opcao) {
                case 1:
                    nivel = NivelAcesso.ADMIN;
                    break;
                case 2:
                    nivel = NivelAcesso.USUARIO;
                    break;
                case 3:
                    nivel = NivelAcesso.CONVIDADO;
                    break;
                case 4:
                    nivel = NivelAcesso.DV;
                    break;
                default:
                    
                    throw new IllegalArgumentException();
            }

            
            System.out.println("Nível de acesso escolhido: " + nivel);

            
            switch (nivel) {
                case ADMIN:
                    System.out.println("Acesso total ao sistema.");
                    break;
                case USUARIO:
                    System.out.println("Acesso limitado: pode usar funções básicas.");
                    break;
                case CONVIDADO:
                    System.out.println("Apenas visualização.");
                    break;
                case DV:
                    System.out.println("DESTRUIR TODO SISTEMA!!.");
                    break;
            }
        } catch (IllegalArgumentException e) {
            
            System.out.println("Opção inválida! Digite 1, 2 ou 3.");
        }

        
        scanner.close();
    }
}