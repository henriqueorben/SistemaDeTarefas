import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> tarefas = new ArrayList<>();

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("\n=====MENU=====");
            System.out.println("1 - Adicionar tarefas");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Remover tarefas");
            System.out.println("4 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.println("Digite a tarefa: ");
                    String tarefa = scanner.nextLine();
                    tarefas.add(tarefa);
                    System.out.println("Tarefa adicionada!");
                    break;

                case 2:
                    if (tarefas.isEmpty()) {
                        System.out.println("Não há tarefas na lista.");
                    } else {
                        System.out.println("\n Suas tarefas: ");
                        for (int i = 1; i < tarefas.size(); i++) {
                            System.out.println(i + " - " + tarefas.get(i));
                        }
                    }
                    break;

                case 3:
                    if (tarefas.isEmpty()) {
                        System.out.println("Não há tarefas para remover");
                    } else {
                        System.out.println("\n Tarefas");
                        for (int i = 0; i < tarefas.size(); i++) {
                            System.out.println(i + "-" + tarefas.get(i));
                        }

                        System.out.println("Digite o numero da tarefa para remover");
                        int index = scanner.nextInt();
                        scanner.nextLine();

                        if (index >= 0 && index < tarefas.size()) {
                            tarefas.remove(index);
                            System.out.println("Tarefa removida!");
                        } else {
                            System.out.println("Número inválido. Tente novamente");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saindo");
                    break;

                default:
                    System.out.println("Opcão inválida. Tente os numeros 1,2,3 ou 4");
            }
        }
        scanner.close();
    }
}




