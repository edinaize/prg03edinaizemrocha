/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.comentario.service;

import br.com.ifba.comentario.entity.Comentario;
import br.com.ifba.comentario.exception.ComentarioInvalidoException;
import br.com.ifba.comentario.repository.ComentarioRepository;
import br.com.ifba.comentario.validar.ValidadorComentario;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.obra.entity.StatusObra;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Service
public class ComentarioService implements ComentarioIService {
    private final ComentarioRepository repository;

    @Override
    public Comentario comentar(Usuario usuario, Obra obra, String texto) {
        if (usuario == null) {
            throw new ComentarioInvalidoException("Faça login para comentar uma obra.");
        }
        if (obra == null) {
            throw new ComentarioInvalidoException("Selecione uma obra.");
        }
        if (obra.getStatus() != StatusObra.PUBLICADA) {
            throw new ComentarioInvalidoException("Só é possível comentar obras publicadas.");
        }
        if (!ValidadorComentario.textoValido(texto)) {
            throw new ComentarioInvalidoException("Digite o comentário.");
        }
        if (!ValidadorComentario.tamanhoValido(texto)) {
            throw new ComentarioInvalidoException("O comentário deve ter no máximo 500 caracteres.");
        }
        return repository.save(new Comentario(texto.trim(), usuario, obra));
    }

    @Override
    public void excluir(Long comentarioId, Usuario solicitante) {
        if (solicitante == null) {
            throw new ComentarioInvalidoException("Faça login para excluir um comentário.");
        }
        Comentario comentario = repository.findById(comentarioId).orElse(null);
        if (comentario == null) {
            throw new ComentarioInvalidoException("Comentário não encontrado.");
        }
        if (comentario.getUsuario().getId() != solicitante.getId()) {
            throw new ComentarioInvalidoException("Você só pode excluir os seus próprios comentários.");
        }
        repository.delete(comentario);
    }

    @Override
    public List<Comentario> listarPorObra(Obra obra) {
        if (obra == null) {
            throw new ComentarioInvalidoException("Selecione uma obra.");
        }
        return repository.findByObraIdOrderByIdAsc(obra.getId());
    }

    @Override
    public long contarComentarios(Obra obra) {
        if (obra == null) {
            return 0;
        }
        return repository.countByObraId(obra.getId());
    }
}
