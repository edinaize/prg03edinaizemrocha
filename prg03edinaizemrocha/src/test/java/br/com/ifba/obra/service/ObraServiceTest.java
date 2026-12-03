/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba.obra.service;

import br.com.ifba.artista.entity.Artista;
import br.com.ifba.obra.entity.CategoriaObra;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.obra.entity.StatusObra;
import br.com.ifba.obra.exception.ObraInvalidaException;
import br.com.ifba.obra.repository.ObraRepository;
import java.lang.reflect.Proxy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 *
 * @author edina
 */
public class ObraServiceTest {
   private int salvos;
    private ObraService service;

    @BeforeEach
    void preparar() {
        salvos = 0;
        ObraRepository repo = (ObraRepository) Proxy.newProxyInstance(
            getClass().getClassLoader(), new Class<?>[]{ObraRepository.class},
            (proxy, metodo, args) -> {
                if (metodo.getName().equals("save")) { salvos++; return args[0]; }
                return null;
            });
        service = new ObraService(repo);
    }

    private Obra obraValida() {
        Obra obra = new Obra();
        obra.setTitulo("Paisagem");
        obra.setCategoria(CategoriaObra.PINTURA);
        obra.setStatus(StatusObra.PUBLICADA);
        obra.setArtista(new Artista("Ana", "ana", "123456"));
        return obra;
    }

    @Test
    void save_obraValida_salva() {
        service.save(obraValida());
        assertEquals(1, salvos);
    }

    @Test
    void save_semTitulo_lancaExcecaoENaoSalva() {
        Obra obra = obraValida();
        obra.setTitulo("   ");
        assertThrows(ObraInvalidaException.class, () -> service.save(obra));
        assertEquals(0, salvos);
    }

    @Test
    void save_semCategoria_lancaExcecaoENaoSalva() {
        Obra obra = obraValida();
        obra.setCategoria(null);
        assertThrows(ObraInvalidaException.class, () -> service.save(obra));
        assertEquals(0, salvos);
    }

    @Test
    void save_semArtista_lancaExcecaoENaoSalva() {
        Obra obra = obraValida();
        obra.setArtista(null);
        assertThrows(ObraInvalidaException.class, () -> service.save(obra));
        assertEquals(0, salvos);
    } 
}
