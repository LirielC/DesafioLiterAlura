package com.alura.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LivroDTO {
    
    @JsonProperty("title")
    private String titulo;
    
    @JsonProperty("languages")
    private List<String> idiomas;
    
    @JsonProperty("download_count")
    private Integer numeroDownloads;
    
    @JsonProperty("authors")
    private List<AutorDTO> autores;
    
    public LivroDTO() {
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public List<String> getIdiomas() {
        return idiomas;
    }
    
    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }
    
    public Integer getNumeroDownloads() {
        return numeroDownloads;
    }
    
    public void setNumeroDownloads(Integer numeroDownloads) {
        this.numeroDownloads = numeroDownloads;
    }
    
    public List<AutorDTO> getAutores() {
        return autores;
    }
    
    public void setAutores(List<AutorDTO> autores) {
        this.autores = autores;
    }
}
