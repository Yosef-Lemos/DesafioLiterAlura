package br.com.literalura.principal;

import java.util.Scanner;

public class Principal {

    private Scanner leitura = new Scanner(System.in);

    public void exibeMenu() {

        int opcao = -1;

        while (opcao != 0) {

            var menu = """
                    
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores
                    4 - Listar autores vivos em determinado ano
                    5 - Listar livros por idioma
                    
                    0 - Sair
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {

                case 1:
                    buscarLivro();
                    break;

                case 2:
                    listarLivros();
                    break;

                case 3:
                    listarAutores();
                    break;

                case 4:
                    listarAutoresPorAno();
                    break;

                case 5:
                    listarLivrosPorIdioma();
                    break;

                case 0:
                    System.out.println("Encerrando aplicação...");
                    break;

                default:
                    System.out.println("Opção inválida");
            }
        }
    }

    private void buscarLivro() {
        System.out.println("Digite o nome do livro:");
    }

    private void listarLivros() {
        System.out.println("Listando livros...");
    }

    private void listarAutores() {
        System.out.println("Listando autores...");
    }

    private void listarAutoresPorAno() {
        System.out.println("Digite o ano:");
    }

    private void listarLivrosPorIdioma() {
        System.out.println("Digite o idioma:");
    }
}