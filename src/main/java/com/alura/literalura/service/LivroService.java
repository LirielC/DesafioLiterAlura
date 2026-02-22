package com.alura.literalura.service;

import com.alura.literalura.dto.AutorDTO;
import com.alura.literalura.dto.GutendexResponse;
import com.alura.literalura.dto.LivroDTO;
import com.alura.literalura.exception.LivroNaoEncontradoException;
import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Livro;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class LivroService {
    
    @Autowired
    private LivroRepository livroRepository;
    
    @Autowired
    private AutorRepository autorRepository;
    
    @Autowired
    private GutendexService gutendexService;
    
    private static final List<String> IDIOMAS_SUPORTADOS = List.of("pt", "en", "es", "fr");
    
    @Transactional
    public Livro buscarESalvarLivro(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio");
        }
        
        GutendexResponse response = gutendexService.buscarLivroPorTitulo(titulo);
        
        if (response == null || response.getResults() == null || response.getResults().isEmpty()) {
            throw new LivroNaoEncontradoException("Nenhum livro encontrado com o título: " + titulo);
        }
        
        LivroDTO livroDTO = response.getResults().get(0);
        
        if (livroDTO.getAutores() == null || livroDTO.getAutores().isEmpty()) {
            throw new LivroNaoEncontradoException("Livro encontrado mas sem informação de autor");
        }
        
        if (livroDTO.getTitulo() == null || livroDTO.getTitulo().trim().isEmpty()) {
            throw new LivroNaoEncontradoException("Livro encontrado mas sem título válido");
        }
        
        AutorDTO autorDTO = livroDTO.getAutores().get(0);
        String nomeAutor = autorDTO.getNome();
        
        Optional<Livro> livroExistente = livroRepository.findByTitulo(livroDTO.getTitulo());
        if (livroExistente.isPresent()) {
            System.out.println("Livro já cadastrado no banco de dados!");
            return livroExistente.get();
        }
        
        Autor autor = autorRepository.findByNome(nomeAutor)
                .orElseGet(() -> {
                    Autor novoAutor = new Autor(
                            nomeAutor,
                            autorDTO.getAnoNascimento(),
                            autorDTO.getAnoFalecimento()
                    );
                    return autorRepository.save(novoAutor);
                });
        
        String idioma = livroDTO.getIdiomas() != null && !livroDTO.getIdiomas().isEmpty() 
                ? livroDTO.getIdiomas().get(0) 
                : "desconhecido";
        
        Livro novoLivro = new Livro(
                livroDTO.getTitulo(),
                idioma,
                livroDTO.getNumeroDownloads()
        );
        novoLivro.setAutor(autor);
        
        return livroRepository.save(novoLivro);
    }
    
    public List<Livro> listarTodosLivros() {
        List<Livro> livros = livroRepository.findAll();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado no banco de dados.");
        }
        return livros;
    }
    
    public List<Livro> listarLivrosPorIdioma(String idioma) {
        if (idioma == null || idioma.trim().isEmpty()) {
            throw new IllegalArgumentException("Idioma não pode ser vazio");
        }
        
        String idiomaLower = idioma.toLowerCase();
        
        if (!IDIOMAS_SUPORTADOS.contains(idiomaLower)) {
            throw new IllegalArgumentException(
                    "Idioma não suportado. Idiomas válidos: pt, en, es, fr"
            );
        }
        
        List<Livro> livros = livroRepository.findByIdioma(idiomaLower);
        
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro encontrado no idioma: " + idioma);
        }
        
        return livros;
    }
    
    public List<Livro> top10LivrosMaisBaixados() {
        List<Livro> livros = livroRepository.findTop10ByOrderByNumeroDownloadsDesc();
        
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado no banco de dados.");
        }
        
        return livros;
    }
    
    public Map<String, Object> obterEstatisticas() {
        Map<String, Object> estatisticas = new HashMap<>();
        
        long totalLivros = livroRepository.count();
        long totalAutores = autorRepository.count();
        Double mediaDownloads = livroRepository.calcularMediaDownloads();
        
        estatisticas.put("totalLivros", totalLivros);
        estatisticas.put("totalAutores", totalAutores);
        estatisticas.put("mediaDownloads", mediaDownloads != null ? mediaDownloads : 0.0);
        
        return estatisticas;
    }
}
