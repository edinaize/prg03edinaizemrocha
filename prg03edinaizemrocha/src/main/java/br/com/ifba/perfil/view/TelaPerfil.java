package br.com.ifba.perfil.view;

import br.com.ifba.obra.view.*;
import br.com.ifba.artista.controller.ArtistaIController;
import br.com.ifba.artista.entity.Artista;
import br.com.ifba.comentario.controller.ComentarioIController;
import br.com.ifba.comentario.entity.Comentario;
import br.com.ifba.comentario.exception.ComentarioInvalidoException;
import br.com.ifba.curtida.controller.CurtidaIController;
import br.com.ifba.curtida.exception.CurtidaInvalidaException;
import br.com.ifba.obra.controller.ObraIController;
import br.com.ifba.obra.entity.Obra;
import br.com.ifba.perfil.entity.Perfil;
import br.com.ifba.seguidor.controller.SeguidorIController;
import br.com.ifba.seguidor.exception.SeguidorInvalidoException;
import br.com.ifba.usuario.controller.UsuarioIController;
import java.awt.Component;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.view.TelaUsuarioListar;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class TelaPerfil extends javax.swing.JFrame {
    // Controller responsável pelo acesso aos dados do usuário 
    private final Usuario usuarioLogado;
    private final Usuario usuarioPerfil;
    private final ObraIController obraController;
    private final CurtidaIController curtidaController;
    private final ComentarioIController comentarioController;
    private final UsuarioIController usuarioController;
    private final ArtistaIController artistaController;
    private final SeguidorIController seguidorController;
    
    private Artista artista;
    
    public TelaPerfil(Usuario usuarioLogado, Usuario usuarioPerfil, UsuarioIController usuarioController,
            ArtistaIController artistaController, ObraIController obraController,
            CurtidaIController curtidaController, ComentarioIController comentarioController,
            SeguidorIController seguidorController) {
        this.usuarioLogado = usuarioLogado;
        this.usuarioPerfil = usuarioPerfil;
        this.usuarioController = usuarioController;
        this.artistaController = artistaController;
        this.obraController = obraController;
        this.curtidaController = curtidaController;
        this.comentarioController = comentarioController;
        this.seguidorController = seguidorController;
        initComponents();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        configurarTabela();
        configurarVisibilidade();
        carregarBiografia();
        carregarContadores();
        carregarObras();
    }
    
    // Perfil do próprio usuário logado
    public TelaPerfil(Usuario usuarioLogado, UsuarioIController usuarioController,
            ArtistaIController artistaController, ObraIController obraController,
            CurtidaIController curtidaController, ComentarioIController comentarioController,
            SeguidorIController seguidorController) {
        this(usuarioLogado, usuarioLogado, usuarioController, artistaController, obraController,
                curtidaController, comentarioController, seguidorController);
    }
   
    private void reabrirPerfil() {
        // busca de novo no banco para mostrar os dados atualizados
        Usuario atualizado = usuarioController.findById(usuarioLogado.getId());
        new TelaPerfil(atualizado, usuarioController, artistaController, obraController,
                curtidaController, comentarioController, seguidorController).setVisible(true);
    }

    private void configurarTabela() {
    DefaultTableModel modelo = (DefaultTableModel) tblObrasPerfil.getModel();
    modelo.setColumnIdentifiers(new String[]{"TÍTULO", "CATEGORIA", "DESCRIÇÃO", "CURTIDAS", "CURTIR", "COMENTAR", "ID"});

    tblObrasPerfil.getTableHeader().setBackground(new java.awt.Color(10,25,50));
    tblObrasPerfil.getTableHeader().setForeground(java.awt.Color.WHITE);
    tblObrasPerfil.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        
    // Ícone de comentario
    tblObrasPerfil.getColumnModel().getColumn(5).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            label.setText("");
            try {
                label.setIcon(new ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/comentario(1).png")));
            } catch(Exception e) {
                  
            }
            label.setHorizontalAlignment(SwingConstants.CENTER);
            return label;
        }
    });
        
        // Ícone de CORAÇÃO
        tblObrasPerfil.getColumnModel().getColumn(4).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,boolean isSelected, boolean hasFocus,int row, int column) {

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
        
        // Colunas de ação com texto centralizado
        javax.swing.table.DefaultTableCellRenderer centro = new javax.swing.table.DefaultTableCellRenderer();
        centro.setHorizontalAlignment(SwingConstants.CENTER);
        for (int coluna = 3; coluna <= 5; coluna++) {
            tblObrasPerfil.getColumnModel().getColumn(coluna).setCellRenderer(centro);
        }

        // Oculta, só guarda o id de cada linha
        tblObrasPerfil.getColumnModel().getColumn(6).setMinWidth(0);
        tblObrasPerfil.getColumnModel().getColumn(6).setMaxWidth(0);
        tblObrasPerfil.getColumnModel().getColumn(6).setWidth(0);
    }

    // Carrega só as obras do artista dono do perfil
    private void carregarObras() {
        DefaultTableModel modelo = (DefaultTableModel) tblObrasPerfil.getModel();
        modelo.setRowCount(0);

        if (artista == null) {
            return;
        }

        try {
            List<Obra> obras = obraController.listarFeed(null, null);
            for (Obra obra : obras) {
                if (obra.getArtista().getId() != artista.getId()) {
                    continue;
                }
                boolean curtiu = curtidaController.jaCurtiu(usuarioLogado, obra);
                modelo.addRow(new Object[]{
                    obra.getTitulo(),
                    obra.getCategoria().getDescricao(),
                    obra.getDescricao(),
                    curtidaController.contarCurtidas(obra),
                    curtiu ? "Descurtir" : "Curtir",
                    "Comentar (" + comentarioController.contarComentarios(obra) + ")",
                    obra.getId()
                });
            }
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            JOptionPane.showMessageDialog(
                    this, "Erro ao carregar obras: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void curtirObra(Obra obra) {
        try {
            curtidaController.alternarCurtida(usuarioLogado, obra);
            carregarObras();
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
                carregarObras();
            }
        } catch (ComentarioInvalidoException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Comentar", JOptionPane.WARNING_MESSAGE);
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            JOptionPane.showMessageDialog(
                this, "Erro ao comentar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Define o que aparece conforme o tipo de usuário
    private void configurarVisibilidade() {
        boolean eArtista = usuarioPerfil instanceof Artista;
        boolean ehProprioPerfil = usuarioLogado.getId() == usuarioPerfil.getId();
        boolean mostrarOpcoesArtista = eArtista && ehProprioPerfil;

        jLabelEslilo.setVisible(eArtista);
        jLabelNomeDoEstilo.setVisible(eArtista);
        jBtcadastrar.setVisible(mostrarOpcoesArtista);
        jButtonEditarRemoverAbreTela.setVisible(mostrarOpcoesArtista);
        // Editar/Remover Usuário só no próprio perfil; Seguir só no perfil de outra pessoa
        jButtonEditarRemover.setVisible(ehProprioPerfil);
        jButtonSeguir.setVisible(!ehProprioPerfil);
        if (!ehProprioPerfil) {
            atualizarTextoSeguir();
        }
        jScrollPane2.setVisible(eArtista);

        if (eArtista) {
            artista = (Artista) usuarioPerfil;
            jLabelNomeDoEstilo.setText(artista.getEstilo());
        }
    }

    // Mostra a biografia salva no perfil do dono (vazia se ele não tiver perfil)
    private void carregarBiografia() {
        Perfil perfil = usuarioPerfil.getPerfil();
        jTextArea1.setText(perfil == null || perfil.getBiografia() == null ? "" : perfil.getBiografia());
        jTextArea1.setEditable(false);
    }

    // Mostra quantos seguidores o dono do perfil tem e quantos ele segue
    private void carregarContadores() {
        try {
            jLabelQtdSeguidores.setText(String.valueOf(seguidorController.contarSeguidores(usuarioPerfil)));
            jLabelQtdSeguindo.setText(String.valueOf(seguidorController.contarSeguindo(usuarioPerfil)));
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            jLabelQtdSeguidores.setText("0");
            jLabelQtdSeguindo.setText("0");
            JOptionPane.showMessageDialog(
                    this, "Erro ao carregar seguidores: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // O botão mostra "Seguir" ou "Deixar de seguir" conforme a situação atual
    private void atualizarTextoSeguir() {
        try {
            boolean segue = seguidorController.jaSegue(usuarioLogado, usuarioPerfil);
            jButtonSeguir.setText(segue ? "Deixar de seguir" : "Seguir");
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            jButtonSeguir.setText("Seguir");
        }
    }

    // Preenche a tabela só com as obras do artista logado
    private void preencherTabela(List<Obra> obras) {
        DefaultTableModel modelo = (DefaultTableModel) tblObrasPerfil.getModel();
        modelo.setRowCount(0);

        for (Obra obra : obras) {
            if (obra.getArtista().getId() != artista.getId()) {
                continue;
            }
            modelo.addRow(new Object[]{
                obra.getTitulo(),
                obra.getCategoria().getDescricao(),
                obra.getStatus().name(),
                obra.getDataPublicacao() == null ? "" : obra.getDataPublicacao().toString(),
                "",
                "",
                obra.getId()
            });
        }
    }

    private void pesquisarObras() {
        String busca = TextBuscar.getText().trim();

        if (busca.isEmpty() || busca.equals("Digite aqui...")) {
            carregarObras();
            return;
        }

        try {
            // categoria nula = todas as categorias
            preencherTabela(obraController.pesquisar(busca, null));
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            JOptionPane.showMessageDialog(
                this, "Erro ao buscar obras: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jColorChooser1 = new javax.swing.JColorChooser();
        jPanel1 = new javax.swing.JPanel();
        TextBuscar = new javax.swing.JTextField();
        jBuscar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabelEslilo = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jButtonVoltar = new javax.swing.JButton();
        jLabelQtdSeguidores = new javax.swing.JLabel();
        jLabelQtdSeguindo = new javax.swing.JLabel();
        jLabelNomeDoEstilo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblObrasPerfil = new javax.swing.JTable();
        jBtcadastrar = new javax.swing.JButton();
        jButtonEditarRemoverAbreTela = new javax.swing.JButton();
        jButtonEditarRemover = new javax.swing.JButton();
        jButtonSeguir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(4, 61, 90));

        TextBuscar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        TextBuscar.setText("Digite aqui...");
        TextBuscar.addActionListener(this::TextBuscarActionPerformed);

        jBuscar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/search.png"))); // NOI18N
        jBuscar.setText("Buscar");
        jBuscar.addActionListener(this::jBuscarActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 204, 255));
        jLabel1.setText("Nome");

        jLabelEslilo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelEslilo.setForeground(new java.awt.Color(255, 204, 255));
        jLabelEslilo.setText("Estilo:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 204, 255));
        jLabel3.setText("Seguindo:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 204, 255));
        jLabel4.setText("Seguidores:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 204, 255));
        jLabel5.setText("Biografia:");

        jButtonVoltar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonVoltar.setText("Voltar");
        jButtonVoltar.addActionListener(this::jButtonVoltarActionPerformed);

        jLabelQtdSeguidores.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelQtdSeguidores.setForeground(new java.awt.Color(255, 204, 255));
        jLabelQtdSeguidores.setText("jLabel6");

        jLabelQtdSeguindo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelQtdSeguindo.setForeground(new java.awt.Color(255, 204, 255));
        jLabelQtdSeguindo.setText("jLabel7");

        jLabelNomeDoEstilo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabelNomeDoEstilo.setForeground(new java.awt.Color(255, 204, 255));
        jLabelNomeDoEstilo.setText("jLabel2");

        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextArea1.setForeground(new java.awt.Color(0, 51, 102));
        jTextArea1.setLineWrap(true);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        tblObrasPerfil.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, "", "", null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "TÍTULO", "CATEGORIA", "TÉCNICA", "DESCRIÇÃO", "CURTIDAS", "CURTIR", "COMENTAR", "ID"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true, true, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblObrasPerfil.setRowHeight(35);
        tblObrasPerfil.setShowGrid(false);
        tblObrasPerfil.setShowHorizontalLines(true);
        tblObrasPerfil.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblObrasPerfilMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblObrasPerfil);

        jBtcadastrar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jBtcadastrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/plus.png"))); // NOI18N
        jBtcadastrar.setText("Publicar Novo");
        jBtcadastrar.addActionListener(this::jBtcadastrarActionPerformed);

        jButtonEditarRemoverAbreTela.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonEditarRemoverAbreTela.setText("Editar/Remover Obras");
        jButtonEditarRemoverAbreTela.addActionListener(this::jButtonEditarRemoverAbreTelaActionPerformed);

        jButtonEditarRemover.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonEditarRemover.setText("Editar/Remover Usuário");
        jButtonEditarRemover.addActionListener(this::jButtonEditarRemoverActionPerformed);

        jButtonSeguir.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonSeguir.setText("Seguir");
        jButtonSeguir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButtonSeguirMouseClicked(evt);
            }
        });
        jButtonSeguir.addActionListener(this::jButtonSeguirActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(54, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabelEslilo, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelNomeDoEstilo))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(TextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(99, 99, 99)
                                .addComponent(jLabel4)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jBtcadastrar))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabelQtdSeguidores)
                                .addGap(73, 73, 73)
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelQtdSeguindo)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButtonSeguir)
                        .addGap(35, 35, 35)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButtonEditarRemover, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButtonEditarRemoverAbreTela, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 774, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(65, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(380, 380, 380)
                .addComponent(jButtonVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBuscar)
                    .addComponent(jBtcadastrar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButtonEditarRemover)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButtonEditarRemoverAbreTela)
                            .addComponent(jButtonSeguir)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jLabelQtdSeguidores)
                            .addComponent(jLabel4)
                            .addComponent(jLabelQtdSeguindo))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelNomeDoEstilo)
                            .addComponent(jLabelEslilo))
                        .addGap(22, 22, 22)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))))
                .addGap(47, 47, 47)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButtonVoltar)
                .addGap(45, 45, 45))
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
    
    }//GEN-LAST:event_TextBuscarActionPerformed

    private void jBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBuscarActionPerformed

        pesquisarObras();
    }//GEN-LAST:event_jBuscarActionPerformed

    private void jButtonVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonVoltarActionPerformed
        new TelaFeedObra(usuarioLogado, usuarioController, artistaController, obraController,
                curtidaController, comentarioController, seguidorController).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonVoltarActionPerformed

    private void tblObrasPerfilMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblObrasPerfilMouseClicked
       int linha = tblObrasPerfil.rowAtPoint(evt.getPoint());
        int coluna = tblObrasPerfil.columnAtPoint(evt.getPoint());

        if (linha == -1 || (coluna != 4 && coluna != 5)) {
            return;
        }

        long id = ((Number) tblObrasPerfil.getValueAt(linha, 6)).longValue();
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
    }//GEN-LAST:event_tblObrasPerfilMouseClicked

    private void jBtcadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtcadastrarActionPerformed
        new TelaObraCadastrar(obraController, artista, this::reabrirPerfil).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jBtcadastrarActionPerformed

    private void jButtonEditarRemoverAbreTelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEditarRemoverAbreTelaActionPerformed
        new TelaObraListar(obraController, artista, this::reabrirPerfil).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonEditarRemoverAbreTelaActionPerformed

    private void jButtonEditarRemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEditarRemoverActionPerformed
        new TelaUsuarioListar(usuarioController, artistaController,
                usuarioLogado.getId(), this::reabrirPerfil).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonEditarRemoverActionPerformed

    private void jButtonSeguirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSeguirActionPerformed
        try {
            seguidorController.alternarSeguir(usuarioLogado, usuarioPerfil);
            atualizarTextoSeguir();
            carregarContadores();
        } catch (SeguidorInvalidoException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Seguir", JOptionPane.WARNING_MESSAGE);
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            JOptionPane.showMessageDialog(
                    this, "Erro ao seguir: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButtonSeguirActionPerformed

    private void jButtonSeguirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButtonSeguirMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonSeguirMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField TextBuscar;
    private javax.swing.JButton jBtcadastrar;
    private javax.swing.JButton jBuscar;
    private javax.swing.JButton jButtonEditarRemover;
    private javax.swing.JButton jButtonEditarRemoverAbreTela;
    private javax.swing.JButton jButtonSeguir;
    private javax.swing.JButton jButtonVoltar;
    private javax.swing.JColorChooser jColorChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabelEslilo;
    private javax.swing.JLabel jLabelNomeDoEstilo;
    private javax.swing.JLabel jLabelQtdSeguidores;
    private javax.swing.JLabel jLabelQtdSeguindo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTable tblObrasPerfil;
    // End of variables declaration//GEN-END:variables

}
