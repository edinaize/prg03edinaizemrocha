/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.seguidor.repository;

import br.com.ifba.seguidor.entity.Seguidor;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author edina
 */
public interface SeguidorIRepository extends JpaRepository<Seguidor, Long> {

    Seguidor findBySeguidorIdAndSeguidoId(long seguidorId, long seguidoId);

    boolean existsBySeguidorIdAndSeguidoId(long seguidorId, long seguidoId);

    // Quantas pessoas seguem o usuário
    long countBySeguidoId(long seguidoId);

    // Quantas pessoas o usuário segue
    long countBySeguidorId(long seguidorId);
}
