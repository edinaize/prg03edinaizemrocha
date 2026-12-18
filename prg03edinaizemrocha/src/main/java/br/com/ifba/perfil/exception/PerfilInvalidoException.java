/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.perfil.exception;

/**
 *
 * @author edina
 */
public class PerfilInvalidoException extends RuntimeException {
    // Representa erros nos dados informados do perfil
    public PerfilInvalidoException(String mensagem) {
        super(mensagem);
    }
}
