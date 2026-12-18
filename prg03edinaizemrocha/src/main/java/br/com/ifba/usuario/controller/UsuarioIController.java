/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.com.ifba.usuario.controller;

import br.com.ifba.usuario.entity.TipoPerfil;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;

/**
 *
 * @author edina
 */
public interface UsuarioIController {
    void save(Usuario usuario);
    Usuario update(Usuario usuario);
    void delete(Long id);
    Usuario findById(Long id);
    List<Usuario> findAll();
    Usuario findByLogin(String login);
    Usuario autenticar(String login, String senha);
    void validarConfirmacaoSenha(String senha, String confirmarSenha);
    List<Usuario> findByNome(String nome);
    // UsuarioIService e UsuarioIController
    void validar(Usuario usuario);
    Usuario criarUsuario(TipoPerfil tipo, String nome, String login, String senha);
    void preencherDadosPessoais(Usuario usuario, String genero,
        String dataNascimento, String telefone, String email);
}
