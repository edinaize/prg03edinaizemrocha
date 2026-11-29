/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.ifba;

import br.com.ifba.artista.controller.ArtistaIController;
import br.com.ifba.login.view.TelaLogin;
import br.com.ifba.usuario.controller.UsuarioIController;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

/**
 *
 * @author edina
 */
@SpringBootApplication
public class Principal {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new SpringApplicationBuilder(Principal.class).headless(false).run(args);

        java.awt.EventQueue.invokeLater(() -> new TelaLogin(
                context.getBean(UsuarioIController.class),
                context.getBean(ArtistaIController.class)).setVisible(true));
    }
}
