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

   @Query("select distinct a from Artista a left join a.obras o "
         + "where (:nome is null or lower(a.nome) like lower(concat('%', :nome, '%'))) "
         + "and (:categoria is null or o.categoria = :categoria)"
         + "order by a.nome")
    List<Artista> search(@Param("nome") String nome,
                         @Param("categoria") CategoriaObra categoria);
}