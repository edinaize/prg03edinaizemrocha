/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.curtida.controller;

import br.com.ifba.obra.entity.Obra;
import br.com.ifba.usuario.entity.Usuario;

/**
 *
 * @author edina
 */
public interface CurtidaIController {
    void curtir(Usuario usuario, Obra obra);
    void removerCurtida(Usuario usuario, Obra obra);
    boolean alternarCurtida(Usuario usuario, Obra obra);
    boolean jaCurtiu(Usuario usuario, Obra obra);
    long contarCurtidas(Obra obra);
}
