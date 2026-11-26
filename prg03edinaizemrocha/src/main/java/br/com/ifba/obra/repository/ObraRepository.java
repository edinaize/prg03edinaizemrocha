/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.obra.repository;

import br.com.ifba.obra.entity.CategoriaObra;
import br.com.ifba.obra.entity.Obra;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author edina
 */
public interface ObraRepository extends JpaRepository<Obra, Long> {

    List<Obra> findByTituloContainingIgnoreCase(String titulo);

    List<Obra> findByTituloContainingIgnoreCaseAndCategoria(String titulo, CategoriaObra categoria);
}
