/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.obra.service;

import br.com.ifba.obra.entity.CategoriaObra;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.obra.entity.StatusObra;
import br.com.ifba.obra.exception.ObraInvalidaException;
import br.com.ifba.obra.repository.ObraRepository;
import br.com.ifba.obra.validar.ValidadorObra;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Service
public class ObraService implements ObraIService {
    private final ObraRepository repository;

    private void validar(Obra obra) {
        
        if (!ValidadorObra.tituloValido(obra.getTitulo())) {
            throw new ObraInvalidaException("Informe o título da obra.");
        }
        if (obra.getCategoria() == null) {
            throw new ObraInvalidaException("Informe a categoria da obra.");
        }
        if (obra.getArtista() == null) {
            throw new ObraInvalidaException("Somente artistas podem publicar obras.");
        }
        if (!ValidadorObra.descricaoValida(obra.getDescricao())) {
            throw new ObraInvalidaException("A descrição deve ter no máximo 1000 caracteres.");
        }
        if (obra.getStatus() == null){ obra.setStatus(StatusObra.RASCUNHO);}
        
        // A data de publicação define a ordem do feed
        if (obra.getStatus() == StatusObra.PUBLICADA && obra.getDataPublicacao() == null) {
            obra.setDataPublicacao(LocalDate.now());
        }

    }

    @Override
    public void save(Obra obra) {
        validar(obra);
        repository.save(obra);
    }

    @Override
    public Obra update(Obra obra) {
        validar(obra);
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
        String filtro = (termo == null) ? "" : termo.trim();
        return categoria == null
                ? repository.search(filtro)
                : repository.searchPorCategoria(filtro, categoria);
    }
    
    @Override
    public List<Obra> listarFeed(String termo, CategoriaObra categoria) {
        String filtro = (termo == null) ? "" : termo.trim();
        return categoria == null
                ? repository.feed(filtro)
                : repository.feedPorCategoria(filtro, categoria);
    }
        @Override
    public List<Obra> listarPorArtista(long artistaId) {
        return repository.listarPorArtista(artistaId);
    }

    @Override
    public List<Obra> pesquisarPorArtista(long artistaId, String termo) {
        String filtro = (termo == null) ? "" : termo.trim();
        return repository.pesquisarPorArtista(artistaId, filtro);
    }
}
