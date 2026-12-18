/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.comentario.exception;

/**
 *
 * @author edina
 */
public class ComentarioInvalidoException extends RuntimeException {
    // Representa erros nas regras de comentário
    public ComentarioInvalidoException(String mensagem) {
        super(mensagem);
    }
}

