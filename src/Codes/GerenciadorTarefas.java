package Codes;

import java.util.ArrayList;

public class GerenciadorTarefas {

    private ArrayList<String> tarefas;

    public GerenciadorTarefas() {
        this.tarefas = new ArrayList<>(20);
    }

    public void adicionarTarefa(String nomeDaTarefa) {
        this.tarefas.add(nomeDaTarefa);
    }

    public boolean removerTarefaPeloIndice(int indice) {
        if (indice >= 0 && indice < this.tarefas.size()) {
            this.tarefas.remove(indice);
            return true;
        }
        return false;
    }

        public boolean listaEstaVazia() {
            return this.tarefas.isEmpty();
        }

        public int obterTamanhoDaLista() {
            return this.tarefas.size();
        }

        public String buscarTarefaPorIndice(int indice) {
            if (indice >= 0 && indice < this.tarefas.size()) {
                return this.tarefas.get(indice);
            }
            return "Indice Invalido!";
        }

        public boolean tarefaExiste(String nomeDaTarefa) {
            return this.tarefas.contains(nomeDaTarefa);
        }

        public int encontrarPosicaoTarefa(String nomeDaTarefa) {
            return this.tarefas.indexOf(nomeDaTarefa);
        }

        public void listarTodasAsTarefas() {
            System.out.println("\n --- LISTA COMPLETA DE TAREFAS ---");
            for (int i = 0; i < tarefas.size(); i++) {
                System.out.println(i+ ": " + tarefas.get(i));
            }
            System.out.println("---------------------------------------");
        }

    }
