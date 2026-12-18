/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.usuario.service;

import br.com.ifba.usuario.repository.FakeUsuarioRepository;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.UsuarioInvalidoException;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 *
 * @author edina
 */
public class UsuarioServiceTest {
    private FakeUsuarioRepository repository;
    private UsuarioIService service;

    @BeforeEach
    void preparar() {
        repository = new FakeUsuarioRepository() {};
        service = new UsuarioService(repository);
    }

    private Usuario usuarioValido() {
        Usuario u = new Usuario("Maria", "maria", "123456");
        u.setDataNascimento("01/01/2000");
        u.setTelefone("71999999999");
        u.setEmail("maria@email.com");
        return u;
    }

    @Test
    void salvaUsuarioValido() {
        service.save(usuarioValido());

        assertEquals(1, repository.findAll().size());
    }

    @Test
    void naoSalvaComCampoObrigatorioVazio() {
        Usuario u = usuarioValido();
        u.setNome("  ");

        assertThrows(UsuarioInvalidoException.class, () -> service.save(u));
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void naoSalvaComEmailNulo() {
        Usuario u = usuarioValido();
        u.setEmail(null);

        assertThrows(UsuarioInvalidoException.class, () -> service.save(u));
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void naoSalvaComSenhaCurta() {
        Usuario u = usuarioValido();
        u.setSenha("12345");

        assertThrows(UsuarioInvalidoException.class, () -> service.save(u));
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void naoSalvaComLoginComPalavraProibida() {
        Usuario u = usuarioValido();
        u.setLogin("admin01");

        assertThrows(UsuarioInvalidoException.class, () -> service.save(u));
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void updateTambemValida() {
        Usuario u = usuarioValido();
        service.save(u);
        u.setSenha("123");

        assertThrows(UsuarioInvalidoException.class, () -> service.update(u));
    }

    @Test
    void updateAtualizaUsuarioValido() {
        Usuario u = usuarioValido();
        service.save(u);
        u.setNome("Maria Silva");

        service.update(u);

        assertEquals("Maria Silva", repository.findById(u.getId()).get().getNome());
    }
    
    @Test
    void naoSalvaComLoginRepetido() {
        service.save(usuarioValido());
        Usuario repetido = usuarioValido();
        repetido.setEmail("outra@email.com");

        assertThrows(UsuarioInvalidoException.class, () -> service.save(repetido));
        assertEquals(1, repository.findAll().size());
    }
    
    @Test
    void naoAtualizaComLoginDeOutroUsuario() {
        service.save(usuarioValido());
        Usuario ariana = usuarioValido();
        ariana.setLogin("ariana");
        ariana.setEmail("ariana@email.com");
        service.save(ariana);

        ariana.setLogin("maria");
        assertThrows(UsuarioInvalidoException.class, () -> service.update(ariana));
    }

    @Test
    void atualizaMantendoOProprioLogin() {
        Usuario u = usuarioValido();
        service.save(u);
        u.setNome("Maria Silva");
        assertDoesNotThrow(() -> service.update(u));
    }
}
