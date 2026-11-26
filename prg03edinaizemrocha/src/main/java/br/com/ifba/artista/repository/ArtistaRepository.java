/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.artista.repository;

import br.com.ifba.artista.entity.Artista;
import br.com.ifba.obra.entity.CategoriaObra;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author edina
 */
public interface ArtistaRepository extends JpaRepository<Artista, Long> {

    List<Artista> findByNomeContainingIgnoreCaseOrderByNomeAsc(String nome);

    @Query("""
           SELECT a FROM Artista a
           WHERE LOWER(a.nome) LIKE LOWER(CONCAT('%', :nome, '%'))
             AND EXISTS (SELECT o.id FROM Obra o
                         WHERE o.artista = a AND o.categoria = :categoria)
           ORDER BY a.nome
           """)
    List<Artista> pesquisarPorNomeECategoria(@Param("nome") String nome,
                                             @Param("categoria") CategoriaObra categoria);
}