/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.curtida.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.obra.entity.Obra;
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
@Table(name = "curtidas",
uniqueConstraints = @UniqueConstraint(name = "uk_curtidas_usuario_obra",
columnNames = {"usuario_id", "obra_id"}))
@NoArgsConstructor
@ToString(exclude = {"usuario", "obra"})
public class Curtida extends PersistenceEntity {

    // Quem curtiu (usuário comum ou artista)
    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    @Getter
    @Setter
    private Usuario usuario;

    // Obra que foi curtida
    @ManyToOne(optional = false)
    @JoinColumn(name = "obra_id", nullable = false)
    @Getter
    @Setter
    private Obra obra;

    public Curtida(Usuario usuario, Obra obra) {
        this.usuario = usuario;
        this.obra = obra;
    }
}