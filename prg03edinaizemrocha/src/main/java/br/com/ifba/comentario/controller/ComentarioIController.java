/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.comentario.controller;

import br.com.ifba.comentario.entity.Comentario;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;

/**
 *
 * @author edina
 */
public interface ComentarioIController {
    Comentario comentar(Usuario usuario, Obra obra, String texto);
    void excluir(Long comentarioId, Usuario solicitante);
    List<Comentario> listarPorObra(Obra obra);
    long contarComentarios(Obra obra);
}
