/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.controller;

import br.com.ifba.usuario.entity.TipoPerfil;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.service.UsuarioIService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

/**
 *
 * @author edina
 */
@RequiredArgsConstructor
@Controller
public class UsuarioController implements UsuarioIController {
    private final UsuarioIService service;

@Override
    public void save(Usuario usuario) {
        service.save(usuario);
    }

    @Override
    public Usuario update(Usuario usuario) {
        return service.update(usuario);
    }

    @Override
    public void delete(Long id) {
        service.delete(id);
    }

    @Override
    public Usuario findById(Long id) {
        return service.findById(id);
    }

    @Override
    public List<Usuario> findAll() {
        return service.findAll();
    }

    @Override
    public Usuario findByLogin(String login) {
        return service.findByLogin(login);
    }
    
    @Override
    public Usuario autenticar(String login, String senha) {
        return service.autenticar(login, senha);
    }

    @Override
    public void validarConfirmacaoSenha(String senha, String confirmarSenha) {
        service.validarConfirmacaoSenha(senha, confirmarSenha);
    }

    @Override
    public List<Usuario> findByNome(String nome) {
        return service.buscarPorNome(nome);
    }
    
    @Override
    public void validar(Usuario usuario) {
        service.validar(usuario);
    }

    @Override
    public Usuario criarUsuario(TipoPerfil tipo, String nome, String login, String senha) {
        return service.criarUsuario(tipo, nome, login, senha);
    }

    @Override
    public void preencherDadosPessoais(Usuario usuario, String genero, String dataNascimento, String telefone, String email) {
        service.preencherDadosPessoais(usuario, genero, dataNascimento, telefone, email);
    }
    
}
