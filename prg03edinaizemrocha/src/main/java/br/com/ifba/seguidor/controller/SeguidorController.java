/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.seguidor.controller;

import br.com.ifba.seguidor.service.SeguidorIService;
import br.com.ifba.usuario.entity.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Controller
public class SeguidorController implements SeguidorIController {
    private final SeguidorIService service;

    @Override
    public boolean alternarSeguir(Usuario seguidor, Usuario seguido) {
        return service.alternarSeguir(seguidor, seguido);
    }

    @Override
    public boolean jaSegue(Usuario seguidor, Usuario seguido) {
        return service.jaSegue(seguidor, seguido);
    }

    @Override
    public long contarSeguidores(Usuario usuario) {
        return service.contarSeguidores(usuario);
    }

    @Override
    public long contarSeguindo(Usuario usuario) {
        return service.contarSeguindo(usuario);
    }
}

