/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.seguidor.service;

import br.com.ifba.seguidor.entity.Seguidor;
import br.com.ifba.seguidor.exception.SeguidorInvalidoException;
import br.com.ifba.seguidor.repository.SeguidorIRepository;
import br.com.ifba.usuario.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Service
public class SeguidorService implements SeguidorIService {
    private final SeguidorIRepository repository;

    @Override
    public boolean alternarSeguir(Usuario seguidor, Usuario seguido) {
        if (seguidor == null) {
            throw new SeguidorInvalidoException("Faça login para seguir alguém.");
        }
        if (seguido == null) {
            throw new SeguidorInvalidoException("Selecione um perfil.");
        }
        if (seguidor.getId() == seguido.getId()) {
            throw new SeguidorInvalidoException("Você não pode seguir o próprio perfil.");
        }

        Seguidor existente = repository.findBySeguidorIdAndSeguidoId(seguidor.getId(), seguido.getId());
        if (existente != null) {
            repository.delete(existente);
            return false;
        }
        repository.save(new Seguidor(seguidor, seguido));
        return true;
    }

    @Override
    public boolean jaSegue(Usuario seguidor, Usuario seguido) {
        if (seguidor == null || seguido == null) {
            return false;
        }
        return repository.existsBySeguidorIdAndSeguidoId(seguidor.getId(), seguido.getId());
    }

    @Override
    public long contarSeguidores(Usuario usuario) {
        return usuario == null ? 0 : repository.countBySeguidoId(usuario.getId());
    }

    @Override
    public long contarSeguindo(Usuario usuario) {
        return usuario == null ? 0 : repository.countBySeguidorId(usuario.getId());
    }
}

