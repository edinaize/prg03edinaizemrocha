/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.seguidor.controller;

import br.com.ifba.usuario.entity.Usuario;

/**
 *
 * @author edina
 */
public interface SeguidorIController {
    boolean alternarSeguir(Usuario seguidor, Usuario seguido);
    boolean jaSegue(Usuario seguidor, Usuario seguido);
    long contarSeguidores(Usuario usuario);
    long contarSeguindo(Usuario usuario);
}
