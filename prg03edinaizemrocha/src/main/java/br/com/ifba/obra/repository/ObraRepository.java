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
         + "where lower(o.titulo) like lower(concat('%', :termo, '%'))")
    List<Obra> search(@Param("termo") String termo);

    @Query("select o from Obra o "
         + "where lower(o.titulo) like lower(concat('%', :termo, '%')) "
         + "and o.categoria = :categoria")
    List<Obra> searchPorCategoria(@Param("termo") String termo,
                                  @Param("categoria") CategoriaObra categoria);

    // Feed: só obras publicadas, buscando pelo título da obra OU pelo nome do artista
    @Query("select o from Obra o "
         + "where o.status = br.com.ifba.obra.entity.StatusObra.PUBLICADA "
         + "and (lower(o.titulo) like lower(concat('%', :termo, '%')) "
         + "     or lower(o.artista.nome) like lower(concat('%', :termo, '%'))) "
         + "order by o.dataPublicacao desc, o.id desc")
    List<Obra> feed(@Param("termo") String termo);

    @Query("select o from Obra o "
         + "where o.status = br.com.ifba.obra.entity.StatusObra.PUBLICADA "
         + "and (lower(o.titulo) like lower(concat('%', :termo, '%')) "
         + "     or lower(o.artista.nome) like lower(concat('%', :termo, '%'))) "
         + "and o.categoria = :categoria "
         + "order by o.dataPublicacao desc, o.id desc")
    List<Obra> feedPorCategoria(@Param("termo") String termo,
                                @Param("categoria") CategoriaObra categoria);

    @Query("select o from Obra o "
         + "where o.artista.id = :artistaId "
         + "order by o.id")
    List<Obra> listarPorArtista(@Param("artistaId") long artistaId);

    @Query("select o from Obra o "
         + "where o.artista.id = :artistaId "
         + "and lower(o.titulo) like lower(concat('%', :termo, '%')) "
         + "order by o.id")
    List<Obra> pesquisarPorArtista(@Param("artistaId") long artistaId,
                                   @Param("termo") String termo);
}
