/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curtida.service;

import br.com.ifba.curtida.entity.Curtida;
import br.com.ifba.curtida.exception.CurtidaInvalidaException;
import br.com.ifba.curtida.repository.CurtidaIRepository;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.obra.entity.StatusObra;
import br.com.ifba.usuario.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Service
public class CurtidaService implements CurtidaIService {
    private final CurtidaIRepository repository;

    // Regras comuns: usuário e obra informados, e obra publicada
    private void validar(Usuario usuario, Obra obra) {
        if (usuario == null) {
            throw new CurtidaInvalidaException("Faça login para curtir uma obra.");
        }
        if (obra == null) {
            throw new CurtidaInvalidaException("Selecione uma obra.");
        }
        if (obra.getStatus() != StatusObra.PUBLICADA) {
            throw new CurtidaInvalidaException("Só é possível curtir obras publicadas.");
        }
    }

    @Override
    public void curtir(Usuario usuario, Obra obra) {
        validar(usuario, obra);
        if (repository.existsByUsuarioIdAndObraId(usuario.getId(), obra.getId())) {
            throw new CurtidaInvalidaException("Você já curtiu esta obra.");
        }
        repository.save(new Curtida(usuario, obra));
    }

    @Override
    public void removerCurtida(Usuario usuario, Obra obra) {
        validar(usuario, obra);
        Curtida curtida = repository.findByUsuarioIdAndObraId(usuario.getId(), obra.getId());
        if (curtida == null) {
            throw new CurtidaInvalidaException("Você ainda não curtiu esta obra.");
        }
        repository.delete(curtida);
    }

    @Override
    public boolean alternarCurtida(Usuario usuario, Obra obra) {
        validar(usuario, obra);
        if (jaCurtiu(usuario, obra)) {
            removerCurtida(usuario, obra);
            return false;
        }
        curtir(usuario, obra);
        return true;
    }

    @Override
    public boolean jaCurtiu(Usuario usuario, Obra obra) {
        if (usuario == null || obra == null) {
            return false;
        }
        return repository.existsByUsuarioIdAndObraId(usuario.getId(), obra.getId());
    }

    @Override
    public long contarCurtidas(Obra obra) {
        if (obra == null) {
            return 0;
        }
        return repository.countByObraId(obra.getId());
    }
}
