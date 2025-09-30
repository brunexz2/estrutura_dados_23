import java.util.Scanner;

enum DiaDaSemana{
    SEGUNDA,
    TERCA,
    QUARTA,
    QUINTA,
    SEXTA,
    SABADO,
    DOMINGO
}
public class Atv1 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Digite o dia da semana (ex: SEGUNDA, TERCA...): ");
        String entrada = scanner.next().toUpperCase(); 
        

        try {
            
            DiaDaSemana dia = DiaDaSemana.valueOf(entrada);

            
            System.out.println("Você escolheu: " + dia);

            
            switch (dia) {
                case SEGUNDA:
                    System.out.println("Projeto de Banco de Dados");
                    break;
                case TERCA:
                    System.out.println("Estrutura de Dados");
                    break;
                case QUARTA:
                    System.out.println("Usabilidade e Metodologias Ageis");
                    break;
                case QUINTA:
                    System.out.println("Pesquisa Operacional");
                    break;
                case SEXTA:
                    System.out.println("Fabrica de software");
                    break;
                case SABADO:
                    System.out.println("Descanso");
                    break;
                case DOMINGO:
                    System.out.println("Final de semana!");
                    break;
                default:
                    System.out.println("Dia comum.");
            }
        } catch (IllegalArgumentException e) {
            
            System.out.println("Dia inválido! Digite um nome correto em maiúsculo (ex: SEGUNDA).");
        }

        
        scanner.close();
    }
}
