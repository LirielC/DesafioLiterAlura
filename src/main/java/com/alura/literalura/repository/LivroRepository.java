package com.alura.literalura.repository;

import com.alura.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
    
    Optional<Livro> findByTitulo(String titulo);
    
    List<Livro> findByIdioma(String idioma);
    
    List<Livro> findTop10ByOrderByNumeroDownloadsDesc();
    
    boolean existsByTituloAndAutorNome(String titulo, String nomeAutor);
    
    long count();
    
    @Query("SELECT AVG(l.numeroDownloads) FROM Livro l")
    Double calcularMediaDownloads();
}
