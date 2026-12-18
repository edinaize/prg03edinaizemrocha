/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.service;

import br.com.ifba.artista.entity.Artista;
import br.com.ifba.usuario.entity.TipoPerfil;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioInvalidoException;
import br.com.ifba.usuario.repository.UsuarioRepository;
import br.com.ifba.usuario.validar.ValidadorUsuario;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 *
 * @author edina
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UsuarioService implements UsuarioIService {
   
    private final UsuarioRepository repository;
    // Regras de negócio do usuário
    @Override
    public void validar(Usuario usuario) {
        if (!ValidadorUsuario.camposPreenchidos(
                usuario.getNome(), usuario.getDataNascimento(), usuario.getTelefone(),
                usuario.getEmail(), usuario.getLogin(), usuario.getSenha())) {
            throw new UsuarioInvalidoException("Preencha todos os campos.");
        }
        if (!ValidadorUsuario.senhaTemTamanhoMinimo(usuario.getSenha())) {
            throw new UsuarioInvalidoException("Senha muito curta. Use pelo menos 6 caracteres.");
        }
        if (ValidadorUsuario.contemPalavraProibida(usuario.getLogin())) {
            throw new UsuarioInvalidoException("Login contém palavra não permitida.");
        }
        Usuario existente = repository.findByLogin(usuario.getLogin());
        if (existente != null && existente.getId()!= usuario.getId()) {
            throw new UsuarioInvalidoException("Este login já está em uso.");
        }
        log.debug("senha forte: {}", ValidadorUsuario.senhaTemTamanhoMinimo(usuario.getSenha()));
    }
    
    @Override
    public void save(Usuario usuario) {
        log.info("Salvando usuário: {}", usuario.getLogin());
        validar(usuario);
        repository.save(usuario);
        log.info("Usuário cadastrado");
    }

    @Override
    public Usuario update(Usuario usuario) {
        validar(usuario);
        return repository.save(usuario);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Usuario findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Usuario> findAll() {
        return repository.findAll();
    }

    @Override
    public Usuario findByLogin(String login) {
        Usuario usuario = repository.findByLogin(login);
        if (usuario == null) {
            log.warn("login inexistente: {}", login);
        }
        return usuario;
    }

        @Override
    public Usuario autenticar(String login, String senha) {
        if (!ValidadorUsuario.camposPreenchidos(login, senha)) {
            throw new UsuarioInvalidoException("Informe o login e a senha.");
        }
        Usuario usuario = repository.findByLogin(login);
        if (usuario == null || !usuario.autenticar(login, senha)) {
            log.warn("tentativa de login negada: {}", login);
            throw new UsuarioInvalidoException("Acesso negado. Login ou senha incorretos.");
        }
        log.info("login liberado: {}", login);
        return usuario;
    }

    @Override
    public void validarConfirmacaoSenha(String senha, String confirmarSenha) {
        if (!ValidadorUsuario.senhasConferem(senha, confirmarSenha)) {
            throw new UsuarioInvalidoException("As senhas não coincidem.");
        }
    }
    
    @Override
    public List<Usuario> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    @Override
    public Usuario criarUsuario(TipoPerfil tipo, String nome, String login, String senha) {
        if (tipo == TipoPerfil.ARTISTA) {
            return new Artista(nome, login, senha);
        }
        return new Usuario(nome, login, senha);
    }

    @Override
    public void preencherDadosPessoais(Usuario usuario, String genero,
        String dataNascimento, String telefone, String email) {
        
        usuario.setGenero(genero);
        usuario.setDataNascimento(dataNascimento);
        usuario.setTelefone(telefone);
        usuario.setEmail(email.trim().isEmpty() ? null : email.trim());
    }
}
