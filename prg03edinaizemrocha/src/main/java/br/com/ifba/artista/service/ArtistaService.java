/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.artista.service;

import br.com.ifba.artista.entity.Artista;
import br.com.ifba.artista.repository.ArtistaRepository;
import br.com.ifba.artista.validar.ValidadorArtista;
import br.com.ifba.obra.entity.CategoriaObra;
import br.com.ifba.usuario.exception.UsuarioInvalidoException;
import br.com.ifba.usuario.service.UsuarioIService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ArtistaService implements ArtistaIService {
    private final ArtistaRepository repository;
    private final UsuarioIService usuarioService;

    // Regras de negócio do artista (inclui as do usuário)
    private void validar(Artista artista) {
        usuarioService.validar(artista);
        if (!ValidadorArtista.estiloValido(artista.getEstilo())) {
            throw new UsuarioInvalidoException("Informe o estilo do artista.");
        }
    }
    
    @Override
    public void save(Artista artista) {
        log.info("Salvando artista: {}", artista.getLogin());
        validar(artista);
        repository.save(artista);
        log.info("Artista cadastrado");
    }

    @Override
    public Artista update(Artista artista) {
        validar(artista);
        return repository.save(artista);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Artista findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Artista> findAll() {
        return repository.findAll();  
    }

    @Override
    public List<Artista> pesquisar(String nome, CategoriaObra categoria) {
        return repository.search(nome, categoria);
    }
    
}
