/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.obra.repository;

import br.com.ifba.obra.entity.CategoriaObra;
import br.com.ifba.obra.entity.Obra;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author edina
 */
public interface ObraRepository extends JpaRepository<Obra, Long> {

   @Query("select o from Obra o "
         + "where (:termo is null or lower(o.titulo) like lower(concat('%', :termo, '%'))) "
         + "and (:categoria is null or o.categoria = :categoria)")
    List<Obra> search(@Param("termo") String termo,
                         @Param("categoria") CategoriaObra categoria);
}
