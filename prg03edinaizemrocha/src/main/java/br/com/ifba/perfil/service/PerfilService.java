/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.perfil.service;

import br.com.ifba.perfil.entity.Perfil;
import br.com.ifba.perfil.repository.PerfilRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@Service
public class PerfilService implements PerfilIService {
    private final PerfilRepository repository;
    
    public PerfilService(PerfilRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Perfil perfil) {
        repository.save(perfil);
    }

    @Override
    public Perfil update(Perfil perfil) {
        return repository.save(perfil);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Perfil findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Perfil> findAll() {
        return repository.findAll();
    }

    @Override
    public Perfil findByUsuarioId(long usuarioId) {
        return repository.findByUsuarioId(usuarioId);
    }

    @Override
    public List<Perfil> buscarPorNomeUsuario(String nome) {
        return repository.findByUsuarioNomeContainingIgnoreCase(nome);
    }
}
