/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.seguidor.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.usuario.entity.Usuario;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author edina
 */
@Entity
@Table(name = "seguidores",
        uniqueConstraints = @UniqueConstraint(name = "uk_seguidores_par",
                columnNames = {"seguidor_id", "seguido_id"}))
@NoArgsConstructor
@ToString(exclude = {"seguidor", "seguido"})
public class Seguidor extends PersistenceEntity {

    // Quem está seguindo
    @ManyToOne(optional = false)
    @JoinColumn(name = "seguidor_id", nullable = false)
    @Getter
    @Setter
    private Usuario seguidor;

    // Quem está sendo seguido
    @ManyToOne(optional = false)
    @JoinColumn(name = "seguido_id", nullable = false)
    @Getter
    @Setter
    private Usuario seguido;

    public Seguidor(Usuario seguidor, Usuario seguido) {
        this.seguidor = seguidor;
        this.seguido = seguido;
    }
}
