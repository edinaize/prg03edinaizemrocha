/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.comentario.validar;

/**
 *
 * @author edina
 */
public class ValidadorComentario {
    // Verifica se o texto foi informado
    public static boolean textoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    // Verifica se o texto cabe na coluna do banco
    public static boolean tamanhoValido(String texto) {
        return texto == null || texto.trim().length() <= 500;
    }
}
