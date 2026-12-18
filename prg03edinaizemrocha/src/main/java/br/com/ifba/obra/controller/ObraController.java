/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.obra.controller;

import br.com.ifba.obra.entity.CategoriaObra;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.obra.service.ObraIService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Controller
public class ObraController implements ObraIController {
    private final ObraIService service;

    
    @Override
    public void save(Obra obra) {
        service.save(obra);
    }

    @Override
    public Obra update(Obra obra) {
        return service.update(obra);
    }

    @Override
    public void delete(Long id) {
        service.delete(id);
    }

    @Override
    public Obra findById(Long id) {
        return service.findById(id);
    }

    @Override
    public List<Obra> findAll() {
        return service.findAll();
    }

    @Override
    public List<Obra> pesquisar(String termo, CategoriaObra categoria) {
        return service.pesquisar(termo, categoria);
    }
    @Override
    public List<Obra> listarFeed(String termo, CategoriaObra categoria) {
        return service.listarFeed(termo, categoria);
    }
    
        @Override
    public List<Obra> listarPorArtista(long artistaId) {
        return service.listarPorArtista(artistaId);
    }

    @Override
    public List<Obra> pesquisarPorArtista(long artistaId, String termo) {
        return service.pesquisarPorArtista(artistaId, termo);
    }
}
