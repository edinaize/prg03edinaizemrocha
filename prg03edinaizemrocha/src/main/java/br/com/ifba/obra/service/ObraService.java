/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.obra.service;

import br.com.ifba.obra.entity.CategoriaObra;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.obra.repository.ObraRepository;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@Service
public class ObraService implements ObraIService {
    private final ObraRepository repository;
    
    public ObraService(ObraRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Obra obra) {
        repository.save(obra);
    }

    @Override
    public Obra update(Obra obra) {
        return repository.save(obra);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Obra findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Obra> findAll() {
        return repository.findAll();
    }

    @Override
    public List<Obra> pesquisar(String termo, CategoriaObra categoria) {
        return repository.search(termo, categoria);
    }
}
