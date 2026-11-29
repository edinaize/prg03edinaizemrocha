/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.artista.repository;

import br.com.ifba.artista.entity.Artista;
import br.com.ifba.obra.entity.CategoriaObra;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.obra.entity.StatusObra;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

/**
 *
 * @author edina
 */
@DataJpaTest
class ArtistaRepositoryTest {

    @Autowired
    private ArtistaRepository repository;

    @Autowired
    private TestEntityManager em;
    
    @BeforeEach
    void prepararDados() {
        Artista carlos = criarArtista("Carlos Pinto", "carlos");
        Artista ana = criarArtista("Ana Pintora", "ana");
        Artista bia = criarArtista("Bia Fotografa", "bia");

        criarObra(carlos, "Paisagem", CategoriaObra.PINTURA);
        criarObra(ana, "Retrato", CategoriaObra.PINTURA);
        criarObra(ana, "Natureza", CategoriaObra.PINTURA);
        criarObra(bia, "Cidade", CategoriaObra.FOTOGRAFIA);

        em.clear();
    }

    @Test
    void deveFiltrarPorNomeECategoriaEmOrdemAlfabetica() {
        List<Artista> resultado = repository.search("pint", CategoriaObra.PINTURA);

        assertEquals(2, resultado.size());
        assertEquals("Ana Pintora", resultado.get(0).getNome());
        assertEquals("Carlos Pinto", resultado.get(1).getNome());
    }

    @Test
    void naoDeveRepetirArtistaComVariasObrasNaMesmaCategoria() {
        assertEquals(1, repository.search("ana", CategoriaObra.PINTURA).size());
    }

    @Test
    void deveIgnorarArtistaSemObraNaCategoria() {
        assertTrue(repository.search("bia", CategoriaObra.PINTURA).isEmpty());
    }

    @Test
    void categoriaNulaDeveTrazerTodasAsCategorias() {
        List<Artista> resultado = repository.search("", null);

        assertEquals(3, resultado.size());
        assertEquals("Ana Pintora", resultado.get(0).getNome());
    }

    private Artista criarArtista(String nome, String login) {
        Artista artista = new Artista(nome, login, "senha123");
        artista.setEstilo("Moderno");
        return em.persist(artista);
    }

    private void criarObra(Artista artista, String titulo, CategoriaObra categoria) {
        Obra obra = new Obra();
        obra.setTitulo(titulo);
        obra.setCategoria(categoria);
        obra.setStatus(StatusObra.PUBLICADA);
        obra.setArtista(artista);
        em.persist(obra);
    }

}