package br.com.ifba.obra.view;

import br.com.ifba.artista.entity.Artista;
import br.com.ifba.obra.controller.ObraIController;
import br.com.ifba.obra.entity.Obra;
import java.awt.Component;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

@SuppressWarnings("serial")
public class TelaObraListar extends javax.swing.JFrame {
    private final ObraIController obraController;
    private final Artista artista;
    private final Runnable voltarPerfil;

    public TelaObraListar(ObraIController obraController, Artista artista, Runnable voltarPerfil) {
        this.obraController = obraController;
        this.artista = artista;
        this.voltarPerfil = voltarPerfil;
        initComponents();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        configurarTabela();
        carregarObras();
    }

    private void configurarTabela() {
        DefaultTableModel modelo = (DefaultTableModel) tblObraListar.getModel();
        modelo.setColumnIdentifiers(new String[]{
            "TÍTULO", "CATEGORIA", "STATUS", "PUBLICAÇÃO", "REMOVER", "EDITAR", "ID"});

        tblObraListar.getTableHeader().setBackground(new java.awt.Color(10,25,50));
        tblObraListar.getTableHeader().setForeground(java.awt.Color.WHITE);
        tblObraListar.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));

        // Ícone de lápis
        tblObraListar.getColumnModel().getColumn(5).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setText("");
                try {
                    label.setIcon(new ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/edit.png")));
                } catch (Exception e) {
                }
                label.setHorizontalAlignment(SwingConstants.CENTER);
                return label;
            }
        });

        // Ícone de lixo
        tblObraListar.getColumnModel().getColumn(4).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                label.setText("");
                try {
                    label.setIcon(new ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/trash.png")));
                } catch (Exception e) {
                }
                label.setHorizontalAlignment(SwingConstants.CENTER);
                return label;
            }
        });

        // Oculta, só guarda o id de cada linha
        tblObraListar.getColumnModel().getColumn(6).setMinWidth(0);
        tblObraListar.getColumnModel().getColumn(6).setMaxWidth(0);
        tblObraListar.getColumnModel().getColumn(6).setWidth(0);
    }

    private void carregarObras() {
        try {
            preencherTabela(obraController.findAll());
        } catch (org.springframework.dao.DataAccessException
                | org.springframework.transaction.TransactionException e) {
            JOptionPane.showMessageDialog(
                    this, "Erro ao carregar obras: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Preenche a tabela só com as obras do artista logado
    private void preencherTabela(List<Obra> obras) {
        DefaultTableModel modelo = (DefaultTableModel) tblObraListar.getModel();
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
        jScrollPane1 = new javax.swing.JScrollPane();
        tblObraListar = new javax.swing.JTable();
        jBuscar = new javax.swing.JButton();
        jBtcadastrar = new javax.swing.JButton();
        Voltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(4, 61, 90));

        TextBuscar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        TextBuscar.setText("Digite aqui...");
        TextBuscar.addActionListener(this::TextBuscarActionPerformed);

        tblObraListar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, "", "", null},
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
                "TÍTULO", "LOGIN", "TÉCNICA", "DESCRIÇÃO", "REMOVER", "EDITAR", "ID"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblObraListar.setRowHeight(35);
        tblObraListar.setShowGrid(false);
        tblObraListar.setShowHorizontalLines(true);
        tblObraListar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblObraListarMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblObraListar);
        if (tblObraListar.getColumnModel().getColumnCount() > 0) {
            tblObraListar.getColumnModel().getColumn(0).setResizable(false);
            tblObraListar.getColumnModel().getColumn(0).setHeaderValue("NOME");
            tblObraListar.getColumnModel().getColumn(1).setResizable(false);
            tblObraListar.getColumnModel().getColumn(1).setHeaderValue("LOGIN");
            tblObraListar.getColumnModel().getColumn(2).setResizable(false);
            tblObraListar.getColumnModel().getColumn(2).setHeaderValue("EMAIL");
            tblObraListar.getColumnModel().getColumn(3).setResizable(false);
            tblObraListar.getColumnModel().getColumn(3).setHeaderValue("TIPO DE PERFIL");
            tblObraListar.getColumnModel().getColumn(4).setHeaderValue("REMOVER");
            tblObraListar.getColumnModel().getColumn(5).setHeaderValue("EDITAR");
            tblObraListar.getColumnModel().getColumn(6).setResizable(false);
            tblObraListar.getColumnModel().getColumn(6).setHeaderValue("ID");
        }

        jBuscar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/search.png"))); // NOI18N
        jBuscar.setText("Buscar");
        jBuscar.addActionListener(this::jBuscarActionPerformed);

        jBtcadastrar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jBtcadastrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/ifba/usuario/imagens/plus.png"))); // NOI18N
        jBtcadastrar.setText("Cadastrar Novo");
        jBtcadastrar.addActionListener(this::jBtcadastrarActionPerformed);

        Voltar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Voltar.setText("Voltar");
        Voltar.addActionListener(this::VoltarActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(51, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(TextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(jBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(Voltar)
                        .addGap(38, 38, 38)
                        .addComponent(jBtcadastrar))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(35, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TextBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBuscar)
                    .addComponent(jBtcadastrar)
                    .addComponent(Voltar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 558, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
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

    private void jBtcadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtcadastrarActionPerformed
        new TelaObraCadastrar(obraController, artista, voltarPerfil).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jBtcadastrarActionPerformed

    private void tblObraListarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblObraListarMouseClicked
        int linha = tblObraListar.rowAtPoint(evt.getPoint());
        int coluna = tblObraListar.columnAtPoint(evt.getPoint());

        if (linha == -1) {
            return;
        }

        long id = ((Number) tblObraListar.getValueAt(linha, 6)).longValue();

        // Remover obra
        if (coluna == 4) {
            int resposta = JOptionPane.showConfirmDialog(
                this, "Deseja realmente remover esta obra?", "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (resposta == JOptionPane.YES_OPTION) {
                try {
                    obraController.delete(id);
                    JOptionPane.showMessageDialog(this, "Obra removida com sucesso!");
                    pesquisarObras();
                } catch (org.springframework.dao.DataAccessException
                        | org.springframework.transaction.TransactionException e) {
                    JOptionPane.showMessageDialog(
                        this, "Erro ao remover obra: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        // Editar obra
        else if (coluna == 5) {
            Obra obra = obraController.findById(id);

            if (obra != null) {
                new TelaObraCadastrar(obraController, artista, obra, voltarPerfil).setVisible(true);
                this.dispose();
            }
        }
         // TODO add your handling code here:
    }//GEN-LAST:event_tblObraListarMouseClicked

    private void VoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VoltarActionPerformed
        voltarPerfil.run();
        this.dispose();
    }//GEN-LAST:event_VoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField TextBuscar;
    private javax.swing.JButton Voltar;
    private javax.swing.JButton jBtcadastrar;
    private javax.swing.JButton jBuscar;
    private javax.swing.JColorChooser jColorChooser1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblObraListar;
    // End of variables declaration//GEN-END:variables

}
