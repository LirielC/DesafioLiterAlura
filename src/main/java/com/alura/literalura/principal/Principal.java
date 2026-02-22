package com.alura.literalura.principal;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Livro;
import com.alura.literalura.service.AutorService;
import com.alura.literalura.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

@Component
public class Principal {
    
    @Autowired
    private LivroService livroService;
    
    @Autowired
    private AutorService autorService;
    
    private Scanner scanner = new Scanner(System.in);
    
    public void exibirMenu() {
        int opcao = -1;
        
        while (opcao != 0) {
            try {
                System.out.println("\n" + "=".repeat(50));
                System.out.println("*** LITERALURA - CATÁLOGO DE LIVROS ***");
                System.out.println("=".repeat(50));
                System.out.println("1 - Buscar livro pelo título");
                System.out.println("2 - Listar livros registrados");
                System.out.println("3 - Listar autores registrados");
                System.out.println("4 - Listar autores vivos em determinado ano");
                System.out.println("5 - Listar livros por idioma");
                System.out.println("6 - Top 10 livros mais baixados");
                System.out.println("7 - Estatísticas");
                System.out.println("8 - Buscar autor por nome");
                System.out.println("0 - Sair");
                System.out.println("=".repeat(50));
                System.out.print("Escolha uma opção: ");
                
                opcao = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcao) {
                    case 1:
                        buscarLivroPorTitulo();
                        break;
                    case 2:
                        listarLivrosRegistrados();
                        break;
                    case 3:
                        listarAutoresRegistrados();
                        break;
                    case 4:
                        listarAutoresVivosPorAno();
                        break;
                    case 5:
                        listarLivrosPorIdioma();
                        break;
                    case 6:
                        top10LivrosMaisBaixados();
                        break;
                    case 7:
                        exibirEstatisticas();
                        break;
                    case 8:
                        buscarAutorPorNome();
                        break;
                    case 0:
                        System.out.println("\nEncerrando aplicação... Até logo!");
                        break;
                    default:
                        System.out.println("\nOpção inválida! Digite um número entre 0 e 8.");
                }
                
            } catch (InputMismatchException e) {
                System.out.println("\nErro: Digite apenas números!");
                scanner.nextLine();
                opcao = -1;
            } catch (Exception e) {
                System.out.println("\nErro: " + e.getMessage());
            }
        }
    }
    
    private void buscarLivroPorTitulo() {
        System.out.println("\n--- BUSCAR LIVRO PELO TÍTULO ---");
        System.out.print("Digite o título do livro: ");
        String titulo = scanner.nextLine();
        
        try {
            Livro livro = livroService.buscarESalvarLivro(titulo);
            System.out.println("\n✓ Livro encontrado e salvo com sucesso!");
            System.out.println(livro);
        } catch (Exception e) {
            System.out.println("Erro ao buscar livro: " + e.getMessage());
        }
    }
    
    private void listarLivrosRegistrados() {
        System.out.println("\n--- LIVROS REGISTRADOS ---");
        List<Livro> livros = livroService.listarTodosLivros();
        
        if (!livros.isEmpty()) {
            livros.forEach(livro -> {
                System.out.println(livro);
                System.out.println();
            });
            System.out.println("Total de livros: " + livros.size());
        }
    }
    
    private void listarAutoresRegistrados() {
        System.out.println("\n--- AUTORES REGISTRADOS ---");
        List<Autor> autores = autorService.listarTodosAutores();
        
        if (!autores.isEmpty()) {
            autores.forEach(autor -> {
                System.out.println("\n" + autor);
            });
            System.out.println("\nTotal de autores: " + autores.size());
        }
    }
    
    private void listarAutoresVivosPorAno() {
        System.out.println("\n--- AUTORES VIVOS EM DETERMINADO ANO ---");
        System.out.print("Digite o ano: ");
        
        try {
            int ano = scanner.nextInt();
            scanner.nextLine();
            
            List<Autor> autores = autorService.listarAutoresVivosPorAno(ano);
            
            if (!autores.isEmpty()) {
                System.out.println("\nAutores vivos no ano " + ano + ":");
                autores.forEach(autor -> {
                    System.out.println("\n" + autor);
                });
                System.out.println("\nTotal de autores: " + autores.size());
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Digite um ano válido (número inteiro)!");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private void listarLivrosPorIdioma() {
        System.out.println("\n--- LISTAR LIVROS POR IDIOMA ---");
        System.out.println("Idiomas disponíveis:");
        System.out.println("pt - Português");
        System.out.println("en - Inglês");
        System.out.println("es - Espanhol");
        System.out.println("fr - Francês");
        System.out.print("\nDigite o código do idioma: ");
        
        String idioma = scanner.nextLine();
        
        try {
            List<Livro> livros = livroService.listarLivrosPorIdioma(idioma);
            
            if (!livros.isEmpty()) {
                System.out.println("\nLivros em " + idioma.toUpperCase() + ":");
                livros.forEach(livro -> {
                    System.out.println(livro);
                    System.out.println();
                });
                System.out.println("Total de livros: " + livros.size());
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private void top10LivrosMaisBaixados() {
        System.out.println("\n--- TOP 10 LIVROS MAIS BAIXADOS ---");
        List<Livro> livros = livroService.top10LivrosMaisBaixados();
        
        if (!livros.isEmpty()) {
            for (int i = 0; i < livros.size(); i++) {
                System.out.println("\n#" + (i + 1));
                System.out.println(livros.get(i));
            }
        }
    }
    
    private void exibirEstatisticas() {
        System.out.println("\n--- ESTATÍSTICAS ---");
        Map<String, Object> estatisticas = livroService.obterEstatisticas();
        
        System.out.println("Total de livros cadastrados: " + estatisticas.get("totalLivros"));
        System.out.println("Total de autores cadastrados: " + estatisticas.get("totalAutores"));
        System.out.printf("Média de downloads: %.2f%n", (Double) estatisticas.get("mediaDownloads"));
    }
    
    private void buscarAutorPorNome() {
        System.out.println("\n--- BUSCAR AUTOR POR NOME ---");
        System.out.print("Digite o nome do autor (ou parte dele): ");
        String nome = scanner.nextLine();
        
        try {
            List<Autor> autores = autorService.buscarAutorPorNome(nome);
            
            if (!autores.isEmpty()) {
                System.out.println("\nAutores encontrados:");
                autores.forEach(autor -> {
                    System.out.println("\n" + autor);
                });
                System.out.println("\nTotal de autores: " + autores.size());
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
