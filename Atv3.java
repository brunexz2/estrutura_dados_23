import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;


enum StatusTarefa {
    PENDENTE,       
    EM_ANDAMENTO,   
    CONCLUIDA   
}


class Tarefa {
    private String descricao;      
    private StatusTarefa status;   

    
    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.status = StatusTarefa.PENDENTE; 
    }

    
    public void iniciar() {
        this.status = StatusTarefa.EM_ANDAMENTO;
    }

    
    public void concluir() {
        this.status = StatusTarefa.CONCLUIDA;
    }

    
    public StatusTarefa getStatus() {
        return status;
    }

    
    public String getDescricao() {
        return descricao;
    }

    
    public void exibirInfo() {
        String cor = ""; 
        switch (status) {
            case PENDENTE -> cor = "\u001B[31m";      
            case EM_ANDAMENTO -> cor = "\u001B[33m";  
            case CONCLUIDA -> cor = "\u001B[32m";     
        }
        String reset = "\u001B[0m"; 
        System.out.println(cor + "Tarefa: " + descricao + " | Status: " + status + reset);
    }
}


public class Atv3 {
    public static void main(String[] args) {
        ArrayList<Tarefa> tarefas = new ArrayList<>(); 
        Scanner sc = new Scanner(System.in);           
        int opcao;                                     

        do {
            
            System.out.println("\n===== GERENCIADOR DE TAREFAS =====");
            System.out.println("1 - Cadastrar tarefa");
            System.out.println("2 - Iniciar tarefa");
            System.out.println("3 - Concluir tarefa");
            System.out.println("4 - Listar tarefas (pendentes primeiro)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch(opcao) {
                case 1 -> {
                    
                    System.out.print("Digite a descrição da tarefa: ");
                    String desc = sc.nextLine();
                    tarefas.add(new Tarefa(desc)); 
                    System.out.println("Tarefa cadastrada!");
                }

                case 2 -> {
                    
                    System.out.print("Digite o número da tarefa para iniciar: ");
                    int numIniciar = sc.nextInt() - 1; 
                    if (numIniciar >= 0 && numIniciar < tarefas.size()) {
                        tarefas.get(numIniciar).iniciar();
                        System.out.println("Tarefa iniciada!");
                    } else {
                        System.out.println("Número inválido!");
                    }
                }

                case 3 -> {
                    
                    System.out.print("Digite o número da tarefa para concluir: ");
                    int numConcluir = sc.nextInt() - 1;
                    if (numConcluir >= 0 && numConcluir < tarefas.size()) {
                        tarefas.get(numConcluir).concluir();
                        System.out.println("Tarefa concluída!");
                    } else {
                        System.out.println("Número inválido!");
                    }
                }

                case 4 -> {
                    
                    System.out.println("\n---- LISTA DE TAREFAS (ORDENADAS POR STATUS) ----");
                    
                    tarefas.sort(Comparator.comparingInt(t -> t.getStatus().ordinal()));
                    for (int i = 0; i < tarefas.size(); i++) {
                        System.out.print((i + 1) + " - "); 
                        tarefas.get(i).exibirInfo();      
                    }
                }

                case 0 -> System.out.println("Saindo do gerenciador...");

                default -> System.out.println("Opção inválida!");
            }

        } while(opcao != 0); 

        sc.close(); 
    }
}