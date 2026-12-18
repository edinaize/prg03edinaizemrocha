package br.com.ifba.obra.view;

import br.com.ifba.artista.controller.ArtistaIController;
import br.com.ifba.artista.entity.Artista;
import br.com.ifba.comentario.controller.ComentarioIController;
import br.com.ifba.comentario.entity.Comentario;
import br.com.ifba.comentario.exception.ComentarioInvalidoException;
import br.com.ifba.obra.controller.ObraIController;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.curtida.controller.CurtidaIController;
import br.com.ifba.curtida.exception.CurtidaInvalidaException;
import br.com.ifba.login.view.TelaLogin;
import br.com.ifba.perfil.view.TelaPerfil;
import br.com.ifba.seguidor.controller.SeguidorIController;
import br.com.ifba.usuario.controller.UsuarioIController;
import br.com.ifba.usuario.entity.Usuario;
import java.awt.BorderLayout;
import java.awt.Component;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

@SuppressWarnings("serial")
public class TelaFeedObra extends javax.swing.JFrame {

    public static Object getInstancia() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    private final Usuario usuarioLogado;
    private final UsuarioIController usuarioController;
    private final ArtistaIController artistaController;
    private final SeguidorIController seguidorController;
    private final ObraIController obraController;
    private final CurtidaIController curtidaController;
    private final ComentarioIController comentarioController;

    public TelaFeedObra(Usuario usuarioLogado, UsuarioIController usuarioController,
            ArtistaIController artistaController, ObraIController obraController,
            CurtidaIController curtidaController, ComentarioIController comentarioController,
            SeguidorIController seguidorController) {
        this.usuarioLogado = usuarioLogado;
        this.usuarioController = usuarioController;
        this.artistaController = artistaController;
        this.seguidorController = seguidorController;
        this.obraController = obraController;
        this.curtidaController = curtidaController;
        this.comentarioController = comentarioController;
        initComponents();
        configurarTabela();
        configurarBotaoArtista();
        carregarFeed();
    }

    private void configurarTabela() {
        
        DefaultTableModel modelo = (DefaultTableModel) tblFeedObra.getModel();
    modelo.setColumnIdentifiers(new String[]{"TÍTULO", "ARTISTA", "CATEGORIA", "CURTIDAS", "CURTIR", "COMENTAR", "ID"});

        tblFeedObra.getTableHeader().setBackground(new java.awt.Color(10,25,50));
        tblFeedObra.getTableHeader().setForeground(java.awt.Color.WHITE);
        tblFeedObra.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        
        // Ícone de lápis
        tblFeedObra.getColumnModel().getColumn(5).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setText("");
                try {
                    label.setIcon(new ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/comentario(1).png")));
                } catch (Exception e) {
                }
                label.setHorizontalAlignment(SwingConstants.CENTER);
                return label;
            }
        });

        // Ícone de lixo
        tblFeedObra.getColumnModel().getColumn(4).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setText("");
                try {
                    label.setIcon(new ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/heart(2).png")));
                } catch (Exception e) {
                }
                label.setHorizontalAlignment(SwingConstants.CENTER);
                return label;
            }
        });

        // Nome do artista parece um link: sublinhado e cursor de mão
        tblFeedObra.getColumnModel().getColumn(1).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setText("<html><u>" + value + "</u></html>");
                return label;
            }
        });
        tblFeedObra.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                if (!javax.swing.SwingUtilities.isLeftMouseButton(e)) {
                    return;
                }
                int linha = tblFeedObra.rowAtPoint(e.getPoint());
                int coluna = tblFeedObra.columnAtPoint(e.getPoint());
                if (linha != -1 && coluna == 1) {
                    abrirPerfilDaLinha(linha);
                }
            }
        });
        tblFeedObra.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(java.awt.event.MouseEvent e) {
                boolean sobreArtista = tblFeedObra.rowAtPoint(e.getPoint()) != -1
                        && tblFeedObra.columnAtPoint(e.getPoint()) == 1;
                tblFeedObra.setCursor(java.awt.Cursor.getPredefinedCursor(
                        sobreArtista ? java.awt.Cursor.HAND_CURSOR : java.awt.Cursor.DEFAULT_CURSOR));
            }
        });

        // Colunas de ação com texto centralizado
        javax.swing.table.DefaultTableCellRenderer centro = new javax.swing.table.DefaultTableCellRenderer();
        centro.setHorizontalAlignment(SwingConstants.CENTER);
        tblFeedObra.getColumnModel().getColumn(3).setCellRenderer(centro);
        tblFeedObra.getColumnModel().getColumn(4).setCellRenderer(centro);
        tblFeedObra.getColumnModel().getColumn(5).setCellRenderer(centro);

        // Oculta, só guarda o id de cada linha
        tblFeedObra.getColumnModel().getColumn(6).setMinWidth(0);
        tblFeedObra.getColumnModel().getColumn(6).setMaxWidth(0);
        tblFeedObra.getColumnModel().getColumn(6).setWidth(0);
    }

    // O botão do canto só existe para artistas e leva à lista das obras dele
    private void configurarBotaoArtista() {
        jBtcadastrar.setText("Minhas Obras");
        jBtcadastrar.setIcon(null);
        jBtcadastrar.setVisible(usuarioLogado instanceof Artista);
    }

    // Abre o perfil do artista da obra da linha clicada (vale para qualquer usuário logado)
    private void abrirPerfilDaLinha(int linha) {
        try {
            long id = ((Number) tblFeedObra.getValueAt(linha, 6)).longValue();
            Obra obra = obraController.findById(id);
            if (obra == null) {
                JOptionPane.showMessageDialog(this, "Obra não encontrada.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            abrirPerfil(obra.getArtista());
        } catch (Throwable e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Não foi possível abrir o perfil: " + e,
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarFeed() {
        try {
            preencherTabela(obraController.listarFeed(null, null));
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            JOptionPane.showMessageDialog(
                    this, "Erro ao carregar o feed: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Preenche a tabela com as obras do feed
    private void preencherTabela(List<Obra> obras) {
        DefaultTableModel modelo = (DefaultTableModel) tblFeedObra.getModel();
        modelo.setRowCount(0);

        for (Obra obra : obras) {
            boolean curtiu = curtidaController.jaCurtiu(usuarioLogado, obra);
            modelo.addRow(new Object[]{
                obra.getTitulo(),
                obra.getArtista().getNome(),
                obra.getCategoria().getDescricao(),
                curtidaController.contarCurtidas(obra),
                curtiu ? "Descurtir" : "Curtir",
                "Comentar (" + comentarioController.contarComentarios(obra) + ")",
                obra.getId()
            });
        }
    }

    // Busca pelo título; campo vazio ou com o texto de ajuda mostra o feed completo
    private void pesquisarFeed() {
        String busca = TextBuscar.getText().trim();

        if (busca.isEmpty() || busca.equals("Digite aqui...")) {
            carregarFeed();
            return;
        }

        try {
            // categoria nula = todas as categorias
            preencherTabela(obraController.listarFeed(busca, null));
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            JOptionPane.showMessageDialog(
                this, "Erro ao buscar obras: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void curtirObra(Obra obra) {
        try {
            curtidaController.alternarCurtida(usuarioLogado, obra);
            pesquisarFeed();
        } catch (CurtidaInvalidaException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Curtir", JOptionPane.WARNING_MESSAGE);
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            JOptionPane.showMessageDialog(
                this, "Erro ao curtir: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Mostra os comentários da obra e permite enviar um novo
    private void comentarObra(Obra obra) {
        try {
            StringBuilder texto = new StringBuilder();
            for (Comentario c : comentarioController.listarPorObra(obra)) {
                texto.append(c.getUsuario().getNome()).append(": ").append(c.getTexto()).append("\n\n");
            }

            JTextArea area = new JTextArea(texto.length() == 0 ? "Nenhum comentário ainda." : texto.toString(), 10, 35);
            area.setEditable(false);
            area.setLineWrap(true);
            area.setWrapStyleWord(true);
            JTextField campo = new JTextField(35);

            JPanel painel = new JPanel(new BorderLayout(0, 8));
            painel.add(new JScrollPane(area), BorderLayout.CENTER);
            painel.add(campo, BorderLayout.SOUTH);

            int opcao = JOptionPane.showOptionDialog(this, painel, "Comentários - " + obra.getTitulo(),
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null,
                    new String[]{"Comentar", "Fechar"}, "Comentar");

            if (opcao == 0) {
                comentarioController.comentar(usuarioLogado, obra, campo.getText());
                pesquisarFeed();
            }
        } catch (ComentarioInvalidoException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Comentar", JOptionPane.WARNING_MESSAGE);
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            JOptionPane.showMessageDialog(
                this, "Erro ao comentar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jColorChooser1 = new javax.swing.JColorChooser();
        jPanel1 = new javax.swing.JPanel();
        TextBuscar = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblFeedObra = new javax.swing.JTable();
        jBuscar = new javax.swing.JButton();
        jBtcadastrar = new javax.swing.JButton();
        jButtonMeuPerfil = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(4, 61, 90));

        TextBuscar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        TextBuscar.setText("Digite aqui...");
        TextBuscar.addActionListener(this::TextBuscarActionPerformed);

        tblFeedObra.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, "", "", null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "TÍTULO", "ARTISTA", "CATEGORIA", "CURTIDAS", "CURTIR", "COMENTAR", "ID"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblFeedObra.setRowHeight(35);
        tblFeedObra.setShowGrid(false);
        tblFeedObra.setShowHorizontalLines(true);
        tblFeedObra.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblFeedObraMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblFeedObra);
        if (tblFeedObra.getColumnModel().getColumnCount() > 0) {
            tblFeedObra.getColumnModel().getColumn(0).setResizable(false);
            tblFeedObra.getColumnModel().getColumn(0).setHeaderValue("NOME");
            tblFeedObra.getColumnModel().getColumn(1).setResizable(false);
            tblFeedObra.getColumnModel().getColumn(1).setHeaderValue("LOGIN");
            tblFeedObra.getColumnModel().getColumn(2).setResizable(false);
            tblFeedObra.getColumnModel().getColumn(2).setHeaderValue("EMAIL");
            tblFeedObra.getColumnModel().getColumn(3).setResizable(false);
            tblFeedObra.getColumnModel().getColumn(3).setHeaderValue("TIPO DE PERFIL");
            tblFeedObra.getColumnModel().getColumn(4).setHeaderValue("REMOVER");
            tblFeedObra.getColumnModel().getColumn(5).setHeaderValue("EDITAR");
            tblFeedObra.getColumnModel().getColumn(6).setResizable(false);
            tblFeedObra.getColumnModel().getColumn(6).setHeaderValue("ID");
        }

        jBuscar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/search.png"))); // NOI18N
        jBuscar.setText("Buscar");
        jBuscar.addActionListener(this::jBuscarActionPerformed);

        jBtcadastrar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jBtcadastrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/plus.png"))); // NOI18N
        jBtcadastrar.setText("Cadastrar Novo");
        jBtcadastrar.addActionListener(this::jBtcadastrarActionPerformed);

        jButtonMeuPerfil.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonMeuPerfil.setText("Meu Perfil");
        jButtonMeuPerfil.addActionListener(this::jButtonMeuPerfilActionPerformed);

        jButton1.setText("Sair");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(106, 106, 106)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(TextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(jBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jBtcadastrar)
                .addGap(46, 46, 46)
                .addComponent(jButtonMeuPerfil)
                .addGap(40, 40, 40))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(35, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBuscar)
                    .addComponent(jBtcadastrar)
                    .addComponent(jButtonMeuPerfil))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 558, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addGap(26, 26, 26))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TextBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextBuscarActionPerformed
        pesquisarFeed();
    }//GEN-LAST:event_TextBuscarActionPerformed

    private void jBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBuscarActionPerformed
        
        pesquisarFeed();
    }//GEN-LAST:event_jBuscarActionPerformed

    private void jBtcadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtcadastrarActionPerformed
        new TelaObraListar(obraController,(Artista) usuarioLogado,() -> {
            new TelaFeedObra(
                usuarioLogado,
                usuarioController,
                artistaController,
                obraController,
                curtidaController,
                comentarioController,
                seguidorController
            ).setVisible(true);
        }
    ).setVisible(true);

    this.dispose();
    }//GEN-LAST:event_jBtcadastrarActionPerformed

    private void tblFeedObraMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblFeedObraMouseClicked
        int linha = tblFeedObra.rowAtPoint(evt.getPoint());
        int coluna = tblFeedObra.columnAtPoint(evt.getPoint());

        if (linha == -1 || (coluna != 4 && coluna != 5)) {
            return;
        }

        long id = ((Number) tblFeedObra.getValueAt(linha, 6)).longValue();
        Obra obra = obraController.findById(id);
        if (obra == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma obra.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (coluna == 4) {
            curtirObra(obra);
        } else {
            comentarObra(obra);
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_tblFeedObraMouseClicked

    private void jButtonMeuPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonMeuPerfilActionPerformed
        abrirPerfil(usuarioLogado);
    }//GEN-LAST:event_jButtonMeuPerfilActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int opcao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente sair?", "Sair", JOptionPane.YES_NO_OPTION);

        if (opcao != JOptionPane.YES_OPTION) {
            return;
        }

        this.dispose();                       // fecha o feed
        TelaLogin.getInstancia().exibir();    // volta pro login, com os campos limpos        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

     private void abrirPerfil(Usuario dono) {
        new TelaPerfil(usuarioLogado, dono, usuarioController, artistaController, obraController,
                curtidaController, comentarioController, seguidorController).setVisible(true);
        this.dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField TextBuscar;
    private javax.swing.JButton jBtcadastrar;
    private javax.swing.JButton jBuscar;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButtonMeuPerfil;
    private javax.swing.JColorChooser jColorChooser1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblFeedObra;
    // End of variables declaration//GEN-END:variables

}
