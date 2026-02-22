package com.alura.literalura.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "autores")
public class Autor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nome;
    
    private Integer anoNascimento;
    
    private Integer anoFalecimento;
    
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Livro> livros = new ArrayList<>();
    
    public Autor() {
    }
    
    public Autor(String nome, Integer anoNascimento, Integer anoFalecimento) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.anoFalecimento = anoFalecimento;
    }
    
    public boolean estavivoNoAno(int ano) {
        if (anoNascimento == null) {
            return false;
        }
        boolean nasceuAntes = anoNascimento <= ano;
        boolean naoFaleceuOuFaleceuDepois = (anoFalecimento == null || anoFalecimento >= ano);
        return nasceuAntes && naoFaleceuOuFaleceuDepois;
    }
    
    public void adicionarLivro(Livro livro) {
        livros.add(livro);
        livro.setAutor(this);
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public Integer getAnoNascimento() {
        return anoNascimento;
    }
    
    public void setAnoNascimento(Integer anoNascimento) {
        this.anoNascimento = anoNascimento;
    }
    
    public Integer getAnoFalecimento() {
        return anoFalecimento;
    }
    
    public void setAnoFalecimento(Integer anoFalecimento) {
        this.anoFalecimento = anoFalecimento;
    }
    
    public List<Livro> getLivros() {
        return livros;
    }
    
    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Autor: ").append(nome).append("\n");
        sb.append("Ano de nascimento: ").append(anoNascimento != null ? anoNascimento : "Desconhecido").append("\n");
        sb.append("Ano de falecimento: ").append(anoFalecimento != null ? anoFalecimento : "Desconhecido").append("\n");
        
        if (!livros.isEmpty()) {
            sb.append("Livros: [");
            sb.append(livros.stream()
                    .map(Livro::getTitulo)
                    .collect(Collectors.joining(", ")));
            sb.append("]");
        }
        
        return sb.toString();
    }
}
