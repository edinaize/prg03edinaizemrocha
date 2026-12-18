/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.comentario.repository;

import br.com.ifba.comentario.entity.Comentario;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author edina
 */
public interface ComentarioRepository extends JpaRepository<Comentario, Long>{
    // Do comentário mais antigo para o mais novo
    List<Comentario> findByObraIdOrderByIdAsc(long obraId);

    long countByObraId(long obraId);
}
