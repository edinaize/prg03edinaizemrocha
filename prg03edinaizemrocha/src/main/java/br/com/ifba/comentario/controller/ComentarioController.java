/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.comentario.controller;

import br.com.ifba.comentario.entity.Comentario;
import br.com.ifba.comentario.service.ComentarioIService;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Controller
public class ComentarioController implements ComentarioIController {
    private final ComentarioIService service;

    @Override
    public Comentario comentar(Usuario usuario, Obra obra, String texto) {
        return service.comentar(usuario, obra, texto);
    }

    @Override
    public void excluir(Long comentarioId, Usuario solicitante) {
        service.excluir(comentarioId, solicitante);
    }

    @Override
    public List<Comentario> listarPorObra(Obra obra) {
        return service.listarPorObra(obra);
    }

    @Override
    public long contarComentarios(Obra obra) {
        return service.contarComentarios(obra);
    }
}

