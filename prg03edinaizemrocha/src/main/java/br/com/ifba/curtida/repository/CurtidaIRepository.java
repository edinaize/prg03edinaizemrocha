/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.curtida.repository;

import br.com.ifba.curtida.entity.Curtida;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author edina
 */
public interface CurtidaIRepository extends JpaRepository<Curtida, Long> {

    Curtida findByUsuarioIdAndObraId(long usuarioId, long obraId);

    boolean existsByUsuarioIdAndObraId(long usuarioId, long obraId);

    long countByObraId(long obraId);   
}
