/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.perfil.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.usuario.entity.Usuario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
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
@Table(name = "perfis")
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "usuario")
public class Perfil extends PersistenceEntity{
    
    // Atributos que representam os dados do perfil
    @Column(length = 500)
    @Getter
    @Setter
    private String foto;
    
    @Getter
    @Setter
    private String descricao;
    
    @Transient
    @Getter
    @Setter
    private int qtdSeguidores;
    
    @Transient
    @Getter
    @Setter
    private int qtdSeguindo;
    
    @Column(length = 1000)
    @Getter
    @Setter
    private String biografia;
    
    @Column(length = 255)
    @Getter
    @Setter
    private String localizacao;
    
    @Column(name = "area_atuacao")
    @Getter
    @Setter
    private String areaAtuacao;
    
    // Cada usuário (ou artista) possui no máximo um perfil
    @OneToOne(optional = false)
    @JoinColumn(name = "usuario_id", nullable = false, unique = true)
    @Getter
    @Setter
    private Usuario usuario;

}
