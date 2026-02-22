package com.alura.literalura.service;

import com.alura.literalura.dto.GutendexResponse;
import com.alura.literalura.exception.ApiException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

@Service
public class GutendexService {
    
    private static final String BASE_URL = "https://gutendex.com/books/";
    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    
    public GutendexService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }
    
    public GutendexResponse buscarLivroPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio");
        }
        
        try {
            String url = BASE_URL + "?search=" + titulo.replace(" ", "%20");
            
            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
            headers.set("Accept", "application/json");
            
            HttpEntity<String> entity = new HttpEntity<>(headers);
            
            ResponseEntity<String> responseEntity = restTemplate.exchange(
                url, 
                HttpMethod.GET, 
                entity, 
                String.class
            );
            
            String jsonString = responseEntity.getBody();
            
            if (jsonString == null || jsonString.isEmpty()) {
                throw new ApiException("Resposta vazia da API Gutendex");
            }
            
            GutendexResponse response = objectMapper.readValue(jsonString, GutendexResponse.class);
            
            return response;
        } catch (HttpClientErrorException e) {
            throw new ApiException("Erro ao buscar livro na API Gutendex (código " + e.getStatusCode() + ")", e);
        } catch (HttpServerErrorException e) {
            throw new ApiException("Servidor da API Gutendex indisponível (código " + e.getStatusCode() + ")", e);
        } catch (ResourceAccessException e) {
            throw new ApiException("Não foi possível conectar à API Gutendex. Verifique sua conexão com a internet.", e);
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            throw new ApiException("Erro inesperado ao consultar API Gutendex: " + e.getMessage(), e);
        }
    }
}
