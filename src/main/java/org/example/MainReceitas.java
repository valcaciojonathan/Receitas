package org.example;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;



public class MainReceitas {

    private static final ReceitaManager manager = new ReceitaManager("receitas.json");
    private static final Scanner sc = new Scanner(System.in);
    private static LivroReceitas livroReceitas;
    public static void main(String[] args) {
livroReceitas = manager.carregar();
        System.out.println("Meu livro de Receitas Digital");

        int opt = 0;
        while (opt != 5) {
            exibirMenu();
            try {
                opt = sc.nextInt();
                sc.nextLine();
                switch (opt) {
                    case 1: adicionarReceita(); break;
                    case 2: listarReceitas(); break;
                    case 3: verDetalhesReceita(); break;
                    case 4: removerReceita(); break;
                    case 5:
                        System.out.println("Salvando livro de receitas...");; break;
                    default:
                        System.out.println("Opção inválida!"); break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor, digite um número");
                sc.nextLine();
            }
        }
        manager.salvar(livroReceitas);
        System.out.println("Receitas salvas com sucesso em 'receitas.json'.");


    }

    private static void exibirMenu() {
        System.out.println("""
                Livro de Receitas
                1 - Adicionar Nova Receita
                2 - Listar Receitas (Resumo)
                3 - Ver Detalhes da Receita
                4 - Remover Receita
                5 - Sair e Salvar""");
        System.out.print("Escolha uma opção: ");
    }

    private static void adicionarReceita() {
        System.out.println("\n Adicionar nova Receita");
        System.out.println("Nome da Receita: ");
        String nome = sc.nextLine();

        int tempo = 0;
        try {
            System.out.print("Tempo de preparo (em minutos): ");
            tempo = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Tempo inválido. Definido como 0.");
            sc.nextLine();
        }

        List<String> ingredientes = new ArrayList<>();
        String ingrediente = "";
        System.out.println("Digite os ingredientes (digite 'fim' para terminar):");
        while (true) {
            System.out.print("- ");
            ingrediente = sc.nextLine();
            if (ingrediente.equalsIgnoreCase("fim")) {
                break;
            }
            if (!ingredientes.isBlank()) {
                ingredientes.add(ingrediente);
            }
        }

        if (ingredientes.isEmpty()) {
            System.out.println("Uma receita precaisa de ingredientes. Cadastro Cancelado.");
            return;
        }

        Receita novaReceita = new Receita(nome, tempo, ingredientes);
        livroReceitas.getReceitas().add(novaReceita);
        System.out.println("Receita '" + nome + "' adicionada com sucesso!");

        }

        private static void listarReceitas() {
            System.out.println("\nMinhas Receitas");
            List<Receita> receitas = livroReceitas.getReceitas();
            if (receitas.isEmpty()) {
                System.out.println("Nenhuma receita cadastrada.");
                return;
            }

            for (int i = 0; i < receitas.size(); i++) {
                Receita r = receitas.get(i);
                System.out.printf("%d. %s (%d minutos)\n", (i + 1), r.getNome(), r.getTempo);
            }

    }

}