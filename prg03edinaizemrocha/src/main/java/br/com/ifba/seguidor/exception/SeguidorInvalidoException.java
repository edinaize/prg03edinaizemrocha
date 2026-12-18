/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.seguidor.exception;

/**
 *
 * @author edina
 */
public class SeguidorInvalidoException extends RuntimeException {
    // Representa erros nas regras de seguir
    public SeguidorInvalidoException(String mensagem) {
        super(mensagem);
    }
}
