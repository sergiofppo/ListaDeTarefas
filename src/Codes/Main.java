package Codes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        int escolha = -1;

        while (escolha != 0) {
            System.out.println("\n Gerenciador de Tarefas ");
            System.out.println("1. Adicionar nova tarefa");
            System.out.println("2. Listar todas as tarefas");
            System.out.println("3. Remover uma tarefa (pelo numero)");
            System.out.println("4. Verificar tamanho da lista");
            System.out.println("5. Verificar se a lista esta vazia");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opçao: ");

            if (scan.hasNextInt()) {
                escolha = scan.nextInt();
            } else {
                System.out.println("Por favor, digite um número valido.");
                scan.next();
                continue;
            }

            scan.nextLine();

            switch (escolha) {
                case 1:
                    System.out.print("Digite o nome da nova tarefa: ");
                    String novaTarefa = scan.nextLine();
                    gerenciador.adicionarTarefa(novaTarefa);
                    System.out.println("Tarefa '" + novaTarefa + "' adicionada com sucesso!");
                    break;
                case 2:
                    gerenciador.listarTodasAsTarefas();
                    break;
                case 3:
                    System.out.print("Digite o número da tarefa que deseja remover: ");
                    if (scan.hasNextInt()) {
                        int indiceParaRemover = scan.nextInt();
                        scan.nextLine();
                        if (gerenciador.removerTarefaPeloIndice(indiceParaRemover)) {
                            System.out.println("Tarefa removida com sucesso.");
                        } else {
                            System.out.println("Falha ao remover. Indice não encontrado.");
                        }
                    } else {
                        System.out.println("Por favor, digite um número de tarefa valido.");
                        scan.nextLine();
                    }
                    break;
                case 4:
                    System.out.println("A lista tem " + gerenciador.obterTamanhoDaLista() + " tarefas.");
                    break;
                case 5:
                    System.out.println("A lista esta vazia? " + gerenciador.listaEstaVazia());
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opçao invalida, Tente novamente.");
                    break;
            }
        }

        scan.close();
    }
}
