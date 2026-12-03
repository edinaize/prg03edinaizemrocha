/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.obra.exception;

/**
 *
 * @author edina
 */
public class ObraInvalidaException extends RuntimeException{
    // Representa erros nos dados informados da obra
    public ObraInvalidaException(String mensagem) {
        super(mensagem);
    }
}
