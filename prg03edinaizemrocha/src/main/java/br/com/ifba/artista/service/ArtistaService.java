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
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@Service
public class ArtistaService implements ArtistaIService {
    private final ArtistaRepository repository;
    private final UsuarioIService usuarioService;
    
    public ArtistaService(ArtistaRepository repository, UsuarioIService usuarioService) {
        this.repository = repository;
        this.usuarioService = usuarioService;
    }

    // Regras de negócio do artista (inclui as do usuário)
    private void validar(Artista artista) {
        usuarioService.validar(artista);
        if (!ValidadorArtista.estiloValido(artista.getEstilo())) {
            throw new UsuarioInvalidoException("Informe o estilo do artista.");
        }
    }
    
    @Override
    public void save(Artista artista) {
        validar(artista);
        repository.save(artista);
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
