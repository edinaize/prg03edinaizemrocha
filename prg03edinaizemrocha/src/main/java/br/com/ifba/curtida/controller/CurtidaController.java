/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curtida.controller;

import br.com.ifba.curtida.service.CurtidaIService;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.usuario.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Controller
public class CurtidaController implements CurtidaIController {
    private final CurtidaIService service;

    @Override
    public void curtir(Usuario usuario, Obra obra) {
        service.curtir(usuario, obra);
    }

    @Override
    public void removerCurtida(Usuario usuario, Obra obra) {
        service.removerCurtida(usuario, obra);
    }

    @Override
    public boolean alternarCurtida(Usuario usuario, Obra obra) {
        return service.alternarCurtida(usuario, obra);
    }

    @Override
    public boolean jaCurtiu(Usuario usuario, Obra obra) {
        return service.jaCurtiu(usuario, obra);
    }

    @Override
    public long contarCurtidas(Obra obra) {
        return service.contarCurtidas(obra);
    }
}
