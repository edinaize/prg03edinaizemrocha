/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.perfil.service;

import br.com.ifba.perfil.entity.Perfil;
import br.com.ifba.perfil.exception.PerfilInvalidoException;
import br.com.ifba.perfil.repository.PerfilRepository;
import br.com.ifba.perfil.validar.ValidadorPerfil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Service
public class PerfilService implements PerfilIService {
    private final PerfilRepository repository;
    
     private void validar(Perfil perfil) {
        if (perfil.getUsuario() == null) {
            throw new PerfilInvalidoException("Informe o usuário dono do perfil.");
        }
        if (!ValidadorPerfil.biografiaValida(perfil.getBiografia())) {
            throw new PerfilInvalidoException("A biografia deve ter no máximo 1000 caracteres.");
        }
        // Cada usuário (ou artista) possui no máximo um perfil
        Perfil existente = repository.findByUsuarioId(perfil.getUsuario().getId());
        if (existente != null && existente.getId() != perfil.getId()) {
            throw new PerfilInvalidoException("Este usuário já possui um perfil.");
        }
    }

    @Override
    public void save(Perfil perfil) {
        validar(perfil);
        repository.save(perfil);
    }

    @Override
    public Perfil update(Perfil perfil) {
        validar(perfil);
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
