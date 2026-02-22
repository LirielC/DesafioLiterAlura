package com.alura.literalura.service;

import com.alura.literalura.model.Autor;
import com.alura.literalura.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {
    
    @Autowired
    private AutorRepository autorRepository;
    
    public List<Autor> listarTodosAutores() {
        List<Autor> autores = autorRepository.findAll();
        
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor cadastrado no banco de dados.");
        }
        
        return autores;
    }
    
    public List<Autor> listarAutoresVivosPorAno(int ano) {
        if (ano < 0 || ano > 9999) {
            throw new IllegalArgumentException("Ano inválido. Digite um ano válido.");
        }
        
        List<Autor> autores = autorRepository.findAutoresVivosNoAno(ano);
        
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor encontrado vivo no ano: " + ano);
        }
        
        return autores;
    }
    
    public List<Autor> buscarAutorPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        
        List<Autor> autores = autorRepository.findByNomeContainingIgnoreCase(nome);
        
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor encontrado com o nome: " + nome);
        }
        
        return autores;
    }
}
