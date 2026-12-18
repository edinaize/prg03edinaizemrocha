/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.perfil.entity.Perfil;
import br.com.ifba.usuario.interfaces.Autenticavel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author edina
 */
@Entity
@Table(name = "usuarios")
@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"senha", "perfil"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Usuario extends PersistenceEntity implements Autenticavel {
    
    @Column(nullable = false)
    @Getter
    @Setter
    private String nome;
    
    @Getter
    @Setter
    private String genero;
    
    @Column(name = "data_nascimento")
    @Getter
    @Setter
    private String dataNascimento;
     
    @Getter
    @Setter
    private String telefone;
    
    @Column(unique = true)
    @Getter
    @Setter
    private String email;
    
    // Login é a identidade do usuário
    @Column(nullable = false, unique = true)
    @EqualsAndHashCode.Include
    @Getter
    @Setter
    private String login;
    
    @Column(nullable = false)
    @Getter
    @Setter
    private String senha;
    
    // Tipo de perfil: USUARIO ou ARTISTA
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_perfil", nullable = false, length = 20)
    @Getter
    @Setter
    private TipoPerfil tipoPerfil = TipoPerfil.USUARIO;
    
    // Perfil associado ao usuário
    @OneToOne(mappedBy = "usuario", cascade = jakarta.persistence.CascadeType.REMOVE)
    @Getter
    @Setter
    private Perfil perfil;
    
    // Construtor com os atributos principais
    public Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    @Override 
    // Recebe o login e a senha informados
    public boolean autenticar(String login, String senha) {
        // Compara os dados informados com os dados do usuário
        return this.login.equals(login) && this.senha.equals(senha);
    }
    
    public String descreverPerfil() {
        return "Usuario: " + nome;
    }
}