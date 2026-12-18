/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.comentario.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.usuario.entity.Usuario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author edina
 */
@Entity
@Table(name = "comentarios")
@NoArgsConstructor
@ToString(exclude = {"usuario", "obra"})
public class Comentario extends PersistenceEntity {

    @Column(nullable = false, length = 500)
    @Getter
    @Setter
    private String texto;

    // Autor do comentário (usuário comum ou artista)
    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    @Getter
    @Setter
    private Usuario usuario;

    // Obra comentada
    @ManyToOne(optional = false)
    @JoinColumn(name = "obra_id", nullable = false)
    @Getter
    @Setter
    private Obra obra;

    public Comentario(String texto, Usuario usuario, Obra obra) {
        this.texto = texto;
        this.usuario = usuario;
        this.obra = obra;
    }
}

