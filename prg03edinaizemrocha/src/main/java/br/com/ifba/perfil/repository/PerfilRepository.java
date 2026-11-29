/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.perfil.repository;

import br.com.ifba.perfil.entity.Perfil;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author edina
 */
public interface PerfilRepository extends JpaRepository<Perfil, Long> {

    Perfil findByUsuarioId(long usuarioId);

    List<Perfil> findByUsuarioNomeContainingIgnoreCase(String nome);
}
