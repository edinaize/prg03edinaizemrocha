/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.obra.entity;

import br.com.ifba.artista.entity.Artista;
import br.com.ifba.infrastructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
/**
 *
 * @author edina
 */
@Entity
@Table(name = "obras")
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "artista")
public class Obra extends PersistenceEntity{
    
    // Caminho da imagem da obra, as telas ainda não usam)
    @Column(length = 500)
    @Getter
    @Setter
    private String imagem;
    
    @Column(nullable = false)
    @Getter
    @Setter
    private String titulo;
    
    @Column(length = 1000)
    @Getter
    @Setter
    private String descricao;
    
    @Column(length = 100)
    @Getter
    @Setter
    private String tecnica;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Getter
    @Setter
    private CategoriaObra categoria;

    @Column(name = "data_publicacao")
    @Getter
    @Setter
    private LocalDate dataPublicacao;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Getter
    @Setter
    private StatusObra status;
    
    // Somente artistas publicam obras
    @ManyToOne(optional = false)
    @JoinColumn(name = "artista_id", nullable = false)
    @Getter
    @Setter
    private Artista artista;
 
    public Obra(int idObra, String titulo) {
        this.titulo = titulo;
        this.status = StatusObra.RASCUNHO;
    }
}
