/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frames;

import dao.OrdemDAO;
import entity.Ordem;
import enuns.StatusConfirmacaoEum;
import java.awt.Color;
import java.awt.Font;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import util.Resposta;

/**
 *
 * @author Marcelo e Ritthy
 */
public class OrdemFrame extends javax.swing.JFrame {

    /**
     * Creates new form CadastroOrdemFrame
     */
    OrdemDAO dao = new OrdemDAO();

    public OrdemFrame() {
        initComponents();
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        habilitarBtnCriarBuscar(true);
        btnEditar.setEnabled(false);
        btnSalvar.setEnabled(false);
        habilitarCaixaTextoOrdemNome(true);
        habilitarTabelaDesabilitaStatus(true);
        limparCamposFocarjtxOrdem();

        util.DesignUtil.aplicarEstilo(btnLimpar);
        util.DesignUtil.aplicarEstilo(btnCriar);
        util.DesignUtil.aplicarEstilo(btnBuscar);
        util.DesignUtil.aplicarEstilo(btnEditar);
        util.DesignUtil.aplicarEstilo(btnMenu);
        util.DesignUtil.aplicarEstilo(btnOperacoes);
        jtxOrdem.requestFocus();

        montarTabela(buscarDados());
    }

    public void removerPrecionamentoBotoes() {
        btnCriar.setSelected(false);
        btnBuscar.setSelected(false);
        btnEditar.setSelected(false);
        btnSalvar.setSelected(false);
        btnLimpar.setSelected(false);
        btnMenu.setSelected(false);
        btnOperacoes.setSelected(false);
    }

    public boolean verificaMudancaDeTela() {
        if (btnSalvar.isEnabled()) {
            // Definimos os textos dos botões
            Object[] opcoes = {"Sim", "Não"};

            int resposta = JOptionPane.showOptionDialog(
                    this,
                    "Se sair, os dados não serão salvos. Deseja sair?",
                    "Confirmação", JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]);

            if (resposta == 0) {
                return true;
            } else {
                return false;
            }
        }
        return true;
    }

    public void habilitarTabelaDesabilitaStatus(boolean estado) {
        tblListagem.setEnabled(estado);//Bloqueia tabela
        jcbStatus.setEnabled(!estado);
    }

    public void habilitarCaixaTextoOrdemNome(boolean estado) {
        jtxOrdem.setEnabled(estado);
        jtxNome.setEnabled(estado);

    }

    public void habilitarBtnCriarBuscar(boolean estado) {
        btnCriar.setEnabled(estado);
        btnBuscar.setEnabled(estado);

    }

    public void limparCamposFocarjtxOrdem() {
        jtxNome.setText(null);
        jtxOrdem.setText(null);
        jtxfDataIncial.setText(null);

        jcbStatus.setSelectedItem(null);
        jtxOrdem.requestFocus();
    }

    public void pegaLinhaSelecionada() {

        int linha = tblListagem.getSelectedRow();
        boolean temSelecao = (linha != -1);

        if (!temSelecao) {
            return; // Sai se não houver seleção
        }

        jtxOrdem.setText(tblListagem.getValueAt(linha, 0).toString());
        jtxNome.setText(tblListagem.getValueAt(linha, 1).toString());
        jtxfDataIncial.setText(tblListagem.getValueAt(linha, 2).toString());
        jcbStatus.setSelectedItem(tblListagem.getValueAt(linha, 3).toString());

        btnEditar.setEnabled(true);
        habilitarBtnCriarBuscar(false);
        habilitarCaixaTextoOrdemNome(false);

    }

    public String formataData(LocalDate data) {

        if (data == null) {
            return "";
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataFormada = data.format(formatter);

        return dataFormada;
    }

    public List<Ordem> buscarDados() {
        if (this.dao == null) {
            this.dao = new OrdemDAO();
        }
        return dao.listarTodasOrdens();

    }

    public void montarTabela(List<Ordem> ordens) {

        tblListagem.setDefaultEditor(Object.class, null);//Bloqueia edição
        tblListagem.setRowHeight(35);

        DefaultTableModel modelo = (DefaultTableModel) tblListagem.getModel();
        modelo.setRowCount(0);//limpa a tabela

        for (Ordem ordem : ordens) {

            String data = formataData(ordem.getDataInicio());

            modelo.addRow(new Object[]{
                ordem.getNumeroOrdem(),
                ordem.getNomeProjeto(),
                data,
                ordem.getStatusOrdemEum()
            });

        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPasswordField1 = new javax.swing.JPasswordField();
        jpFundoAzul = new javax.swing.JPanel();
        jpBranco = new javax.swing.JPanel();
        jpSeparadorAmarelo = new javax.swing.JPanel();
        Menu = new javax.swing.JPanel();
        btnOperacoes = new javax.swing.JToggleButton();
        btnMenu = new javax.swing.JToggleButton();
        jLabel1 = new javax.swing.JLabel();
        jpCabesalho = new javax.swing.JPanel();
        lblEpresa = new javax.swing.JLabel();
        lblNomedoProjeto = new javax.swing.JLabel();
        lblDatInicial = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        jtxNome = new javax.swing.JTextField();
        jtxOrdem = new javax.swing.JTextField();
        jtxfDataIncial = new javax.swing.JFormattedTextField();
        jcbStatus = new javax.swing.JComboBox<>();
        btnBuscar = new javax.swing.JToggleButton();
        jpBotoesCentro = new javax.swing.JPanel();
        btnCriar = new javax.swing.JToggleButton();
        btnEditar = new javax.swing.JToggleButton();
        btnLimpar = new javax.swing.JToggleButton();
        btnSalvar = new javax.swing.JToggleButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblListagem = new javax.swing.JTable();

        jPasswordField1.setText("jPasswordField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gerenciador de Ordens");
        setResizable(false);

        jpFundoAzul.setBackground(new java.awt.Color(192, 208, 217));
        jpFundoAzul.setBorder(javax.swing.BorderFactory.createCompoundBorder(null, javax.swing.BorderFactory.createEmptyBorder(1, 10, 10, 1)));
        jpFundoAzul.setName(""); // NOI18N
        jpFundoAzul.setLayout(new java.awt.GridBagLayout());

        jpBranco.setBackground(new java.awt.Color(255, 254, 254));
        jpBranco.setMaximumSize(new java.awt.Dimension(1200, 800));
        jpBranco.setMinimumSize(new java.awt.Dimension(1200, 800));
        jpBranco.setPreferredSize(new java.awt.Dimension(1200, 780));
        jpBranco.setRequestFocusEnabled(false);

        jpSeparadorAmarelo.setBackground(new java.awt.Color(243, 192, 103));

        javax.swing.GroupLayout jpSeparadorAmareloLayout = new javax.swing.GroupLayout(jpSeparadorAmarelo);
        jpSeparadorAmarelo.setLayout(jpSeparadorAmareloLayout);
        jpSeparadorAmareloLayout.setHorizontalGroup(
            jpSeparadorAmareloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jpSeparadorAmareloLayout.setVerticalGroup(
            jpSeparadorAmareloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 14, Short.MAX_VALUE)
        );

        Menu.setBackground(new java.awt.Color(36, 62, 115));
        Menu.setBorder(javax.swing.BorderFactory.createCompoundBorder(null, javax.swing.BorderFactory.createEmptyBorder(5, 10, 10, 5)));
        Menu.setMaximumSize(new java.awt.Dimension(1200, 110));
        Menu.setMinimumSize(new java.awt.Dimension(1200, 110));
        Menu.setPreferredSize(new java.awt.Dimension(1200, 110));

        btnOperacoes.setBackground(new java.awt.Color(2, 78, 115));
        btnOperacoes.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnOperacoes.setForeground(new java.awt.Color(242, 242, 242));
        btnOperacoes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/setaDireita.png"))); // NOI18N
        btnOperacoes.setMnemonic('p');
        btnOperacoes.setText("Operações");
        btnOperacoes.setToolTipText("Seguir para tela de Operações");
        btnOperacoes.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        btnOperacoes.setIconTextGap(10);
        btnOperacoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOperacoesActionPerformed(evt);
            }
        });

        btnMenu.setBackground(new java.awt.Color(2, 78, 115));
        btnMenu.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(242, 242, 242));
        btnMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/setaEsquera.png"))); // NOI18N
        btnMenu.setMnemonic('M');
        btnMenu.setText("Menu");
        btnMenu.setToolTipText("Voltar para o Menu");
        btnMenu.setIconTextGap(10);
        btnMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Arial", 1, 30)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Gerenciador de Ordens");

        javax.swing.GroupLayout MenuLayout = new javax.swing.GroupLayout(Menu);
        Menu.setLayout(MenuLayout);
        MenuLayout.setHorizontalGroup(
            MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MenuLayout.createSequentialGroup()
                .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(208, 208, 208)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 258, Short.MAX_VALUE)
                .addComponent(btnOperacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        MenuLayout.setVerticalGroup(
            MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MenuLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnOperacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnOperacoes.getAccessibleContext().setAccessibleDescription("Abre a tela de controle de operações e etapas dos processos.");
        btnMenu.getAccessibleContext().setAccessibleDescription("Acesso ao Menu");

        jpCabesalho.setBackground(new java.awt.Color(255, 255, 255));
        jpCabesalho.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblEpresa.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblEpresa.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblEpresa.setText("Ordem Nº :");
        lblEpresa.setAlignmentY(0.0F);
        jpCabesalho.add(lblEpresa, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 110, 49));

        lblNomedoProjeto.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblNomedoProjeto.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblNomedoProjeto.setText("Nome do Projeto :");
        lblNomedoProjeto.setAlignmentY(0.0F);
        jpCabesalho.add(lblNomedoProjeto, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 180, 49));

        lblDatInicial.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblDatInicial.setText("Data Inicial:");
        lblDatInicial.setAlignmentY(0.0F);
        jpCabesalho.add(lblDatInicial, new org.netbeans.lib.awtextra.AbsoluteConstraints(795, 0, -1, 49));

        lblStatus.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblStatus.setText("Status:");
        lblStatus.setAlignmentY(0.0F);
        jpCabesalho.add(lblStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(837, 72, -1, 49));

        jtxNome.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jtxNome.setToolTipText("\"Título ou nome do projeto\"");
        jtxNome.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jtxNome.setMaximumSize(new java.awt.Dimension(186, 26));
        jtxNome.setMinimumSize(new java.awt.Dimension(186, 26));
        jtxNome.setPreferredSize(new java.awt.Dimension(186, 26));
        jtxNome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxNomeActionPerformed(evt);
            }
        });
        jpCabesalho.add(jtxNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(196, 72, 367, 44));
        jtxNome.getAccessibleContext().setAccessibleName("Nome do projeto");
        jtxNome.getAccessibleContext().setAccessibleDescription("Informe o nome identificador do projeto ou serviço a ser realizado.");

        jtxOrdem.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jtxOrdem.setToolTipText("\"Digite o número da ordem\"");
        jtxOrdem.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jtxOrdem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxOrdemActionPerformed(evt);
            }
        });
        jpCabesalho.add(jtxOrdem, new org.netbeans.lib.awtextra.AbsoluteConstraints(196, 0, 367, 44));
        jtxOrdem.getAccessibleContext().setAccessibleName("Número da ordem");
        jtxOrdem.getAccessibleContext().setAccessibleDescription("Campo numérico para identificar e buscar uma ordem de serviço específica no sistema.");

        jtxfDataIncial.setEditable(false);
        jtxfDataIncial.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jtxfDataIncial.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat(""))));
        jtxfDataIncial.setToolTipText("Data gerada automaticamente pelo sistema.");
        jtxfDataIncial.setEnabled(false);
        jtxfDataIncial.setFocusable(false);
        jtxfDataIncial.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jtxfDataIncial.setMaximumSize(new java.awt.Dimension(186, 26));
        jtxfDataIncial.setMinimumSize(new java.awt.Dimension(186, 26));
        jtxfDataIncial.setPreferredSize(new java.awt.Dimension(186, 26));
        jtxfDataIncial.setVerifyInputWhenFocusTarget(false);
        jtxfDataIncial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxfDataIncialActionPerformed(evt);
            }
        });
        jpCabesalho.add(jtxfDataIncial, new org.netbeans.lib.awtextra.AbsoluteConstraints(923, 0, -1, 44));
        jtxfDataIncial.setEditable(false);
        jtxfDataIncial.getAccessibleContext().setAccessibleName("Data de abertura automática");
        jtxfDataIncial.getAccessibleContext().setAccessibleDescription("Este campo é preenchido automaticamente pelo sistema com a data atual e não permite edição.");

        jcbStatus.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        jcbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ANDAMENTO", "CANCELADO", "CONCLUIDO" }));
        jcbStatus.setToolTipText("Mudar status da ordem");
        jcbStatus.setMaximumSize(new java.awt.Dimension(186, 42));
        jcbStatus.setMinimumSize(new java.awt.Dimension(186, 42));
        jcbStatus.setPreferredSize(new java.awt.Dimension(186, 42));
        jcbStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcbStatusActionPerformed(evt);
            }
        });
        jpCabesalho.add(jcbStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(923, 67, -1, 44));
        jcbStatus.getAccessibleContext().setAccessibleName("Status da ordem");
        jcbStatus.getAccessibleContext().setAccessibleDescription("Selecione a situação atual da ordem: ANDAMENTO, CONCLUÍDO ou CANCELADO..");

        btnBuscar.setBackground(new java.awt.Color(22, 71, 115));
        btnBuscar.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(242, 242, 242));
        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/lupa.png"))); // NOI18N
        btnBuscar.setMnemonic('B');
        btnBuscar.setText("Buscar");
        btnBuscar.setToolTipText("\"Pesquisar ordem\"");
        btnBuscar.setMaximumSize(new java.awt.Dimension(140, 41));
        btnBuscar.setMinimumSize(new java.awt.Dimension(140, 41));
        btnBuscar.setPreferredSize(new java.awt.Dimension(140, 41));
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jpCabesalho.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 0, 140, -1));
        btnBuscar.getAccessibleContext().setAccessibleDescription("\"Localiza e exibe na tela os dados referentes ao número da ordem informado.\"");

        jpBotoesCentro.setBackground(new java.awt.Color(255, 255, 255));

        btnCriar.setBackground(new java.awt.Color(22, 71, 115));
        btnCriar.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnCriar.setForeground(new java.awt.Color(242, 242, 242));
        btnCriar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/mais.png"))); // NOI18N
        btnCriar.setMnemonic('c');
        btnCriar.setText("Criar");
        btnCriar.setToolTipText("\"Criar nova ordem\"");
        btnCriar.setMaximumSize(new java.awt.Dimension(140, 41));
        btnCriar.setMinimumSize(new java.awt.Dimension(140, 41));
        btnCriar.setPreferredSize(new java.awt.Dimension(140, 41));
        btnCriar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCriarActionPerformed(evt);
            }
        });

        btnEditar.setBackground(new java.awt.Color(22, 71, 115));
        btnEditar.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(242, 242, 242));
        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/editar.png"))); // NOI18N
        btnEditar.setMnemonic('E');
        btnEditar.setText("Editar");
        btnEditar.setToolTipText("\"Modificar ordem selecionada\"");
        btnEditar.setMaximumSize(new java.awt.Dimension(140, 41));
        btnEditar.setMinimumSize(new java.awt.Dimension(140, 41));
        btnEditar.setPreferredSize(new java.awt.Dimension(140, 41));
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnLimpar.setBackground(new java.awt.Color(22, 71, 115));
        btnLimpar.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnLimpar.setForeground(new java.awt.Color(242, 242, 242));
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/limpar.png"))); // NOI18N
        btnLimpar.setMnemonic('L');
        btnLimpar.setText("Limpar ");
        btnLimpar.setToolTipText("\"Limpar formulário\"");
        btnLimpar.setActionCommand("Limpar");
        btnLimpar.setMaximumSize(new java.awt.Dimension(140, 41));
        btnLimpar.setMinimumSize(new java.awt.Dimension(140, 41));
        btnLimpar.setPreferredSize(new java.awt.Dimension(140, 41));
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        btnSalvar.setBackground(new java.awt.Color(0, 89, 86));
        btnSalvar.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnSalvar.setForeground(new java.awt.Color(242, 242, 242));
        btnSalvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/salvar.png"))); // NOI18N
        btnSalvar.setMnemonic('S');
        btnSalvar.setText("Salvar");
        btnSalvar.setToolTipText("\"Confirmar alterações\"");
        btnSalvar.setMaximumSize(new java.awt.Dimension(140, 41));
        btnSalvar.setMinimumSize(new java.awt.Dimension(140, 41));
        btnSalvar.setPreferredSize(new java.awt.Dimension(140, 41));
        btnSalvar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSalvarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSalvarMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnSalvarMousePressed(evt);
            }
        });
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });
        btnSalvar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnSalvarKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jpBotoesCentroLayout = new javax.swing.GroupLayout(jpBotoesCentro);
        jpBotoesCentro.setLayout(jpBotoesCentroLayout);
        jpBotoesCentroLayout.setHorizontalGroup(
            jpBotoesCentroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpBotoesCentroLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnCriar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(84, 84, 84)
                .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jpBotoesCentroLayout.setVerticalGroup(
            jpBotoesCentroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpBotoesCentroLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jpBotoesCentroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCriar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        btnCriar.getAccessibleContext().setAccessibleDescription("\"Valida os campos preenchidos e registra uma nova ordem de serviço no sistema.\"");
        btnEditar.getAccessibleContext().setAccessibleDescription("Habilita a edição dos campos para atualizar as informações da ordem de serviço escolhida.\"");
        btnLimpar.getAccessibleContext().setAccessibleDescription("\"Apaga todos os textos digitados nos campos para iniciar um novo preenchimento.\"");
        btnSalvar.getAccessibleContext().setAccessibleDescription("Grava permanentemente no sistema as modificações feitas na ordem de serviço atual.");

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setBorder(javax.swing.BorderFactory.createTitledBorder("Lista de Ordens"));
        jScrollPane2.setViewportBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jScrollPane2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jScrollPane2MouseClicked(evt);
            }
        });

        tblListagem.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        tblListagem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Ordem", "Nome do Projeto", "Data Inicial", "Status"
            }
        ));
        tblListagem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblListagemMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tblListagemMousePressed(evt);
            }
        });
        jScrollPane2.setViewportView(tblListagem);
        if (tblListagem.getColumnModel().getColumnCount() > 0) {
            tblListagem.getColumnModel().getColumn(2).setResizable(false);
            tblListagem.getColumnModel().getColumn(3).setResizable(false);
        }
        tblListagem.getTableHeader().setFont(new Font("Arial" ,Font.CENTER_BASELINE,20));

        javax.swing.GroupLayout jpBrancoLayout = new javax.swing.GroupLayout(jpBranco);
        jpBranco.setLayout(jpBrancoLayout);
        jpBrancoLayout.setHorizontalGroup(
            jpBrancoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpBrancoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jpBrancoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jpSeparadorAmarelo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1119, Short.MAX_VALUE))
                .addGap(37, 37, 37))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jpBrancoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jpCabesalho, javax.swing.GroupLayout.PREFERRED_SIZE, 1121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jpBrancoLayout.createSequentialGroup()
                .addGroup(jpBrancoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpBrancoLayout.createSequentialGroup()
                        .addGap(165, 165, 165)
                        .addComponent(jpBotoesCentro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(Menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jpBrancoLayout.setVerticalGroup(
            jpBrancoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpBrancoLayout.createSequentialGroup()
                .addComponent(Menu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jpCabesalho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jpBotoesCentro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jpSeparadorAmarelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );

        jScrollPane2.getAccessibleContext().setAccessibleDescription("Exibe o número da ordem, nome do projeto, data e status das ordens cadastradas.");

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipady = 23;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        jpFundoAzul.add(jpBranco, gridBagConstraints);
        jpBranco.getAccessibleContext().setAccessibleDescription("");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpFundoAzul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpFundoAzul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jtxNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxNomeActionPerformed
        if (btnCriar.isEnabled()) {
            btnCriar.requestFocus();

        }

        if (btnSalvar.isEnabled()) {
            jcbStatus.requestFocus();
        }


    }//GEN-LAST:event_jtxNomeActionPerformed

    private void jtxOrdemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxOrdemActionPerformed
        jtxNome.requestFocus();
    }//GEN-LAST:event_jtxOrdemActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        String numeroAtualNaTela = jtxOrdem.getText().trim();

        //Verificação Básica previnir erros btnEditar ativado
        if (numeroAtualNaTela.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não há nenhuma ordem carregada nos campos para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        jtxOrdem.setName(numeroAtualNaTela);

        // libera os campos e botões para a edição acontecer
        habilitarCaixaTextoOrdemNome(true);
        habilitarTabelaDesabilitaStatus(false); // Libera o status e trava a tabela

        //Configura botões
        btnSalvar.setEnabled(true);
        btnEditar.setEnabled(false);
        btnCriar.setEnabled(false);
        btnBuscar.setEnabled(false);

        jtxOrdem.requestFocus();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnOperacoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOperacoesActionPerformed
        if (verificaMudancaDeTela()) {
            OperaracaoFrame tela = new OperaracaoFrame();
            tela.setVisible(true);
            this.dispose();
        } else {
            jtxOrdem.requestFocus();
            removerPrecionamentoBotoes();

        }
    }//GEN-LAST:event_btnOperacoesActionPerformed

    private void btnCriarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCriarActionPerformed
        String numero = jtxOrdem.getText().trim();
        String nome = jtxNome.getText().trim();
        jtxOrdem.requestFocus();

        //Verificação Básica
        if (numero.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo 'Ordem Nº' é obrigatório!");
            jtxOrdem.requestFocus();
            return;
        }

        if (nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O campo 'Nome do Projeto' é obrigatório!");
            jtxNome.requestFocus();
            return;
        }

        try {
            
            Ordem ordem = new Ordem(numero, nome);
            dao.cadastrar(ordem);
            
            JOptionPane.showMessageDialog(this, "Ordem cadastrada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

            limparCamposFocarjtxOrdem();

        } catch (RuntimeException ex) {
            //Repassa mensgem de erro na classe DAO
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de Duplicidade",
                    JOptionPane.WARNING_MESSAGE);
            jtxOrdem.requestFocus();
        }

        montarTabela(buscarDados());

    }//GEN-LAST:event_btnCriarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String numeroBusca = jtxOrdem.getText().trim();

          //Verificação Básica
        if (numeroBusca.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o número da ordem !", "Aviso",
                    JOptionPane.WARNING_MESSAGE);

            jtxOrdem.requestFocus();
            return;
        }
        try {
            //Buscar os dados para edição
            Ordem ordemEncontrada = dao.buscarOrdemPorNumero(numeroBusca);

            if (ordemEncontrada != null) {
                // SUCESSO: Preenche os campos da tela com os dados do banco
                jtxNome.setText(ordemEncontrada.getNomeProjeto());
                jtxfDataIncial.setText(formataData(ordemEncontrada.getDataInicio()));

                if (ordemEncontrada.getStatusOrdemEum() != null) {
                    jcbStatus.setSelectedItem(ordemEncontrada.getStatusOrdemEum().name());
                }

                //Mostra apenas a Ordem editada
                List<Ordem> listaFiltrada = new ArrayList<>();
                listaFiltrada.add(ordemEncontrada);
                montarTabela(listaFiltrada);
                habilitarCaixaTextoOrdemNome(false);
                habilitarBtnCriarBuscar(true);

            } else {
                // Se o método do DAO retornou null (não achou no banco)
                JOptionPane.showMessageDialog(this, "Nenhuma ordem encontrada com o número: "
                        + numeroBusca, "Não   Encontrado",
                        JOptionPane.INFORMATION_MESSAGE);

                jtxOrdem.requestFocus();
            }

        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Erro ao Carregar Dados", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        removerPrecionamentoBotoes();
        limparCamposFocarjtxOrdem();
        habilitarCaixaTextoOrdemNome(true);
        habilitarBtnCriarBuscar(true);
        btnSalvar.setEnabled(false);
        btnEditar.setEnabled(false);
        habilitarTabelaDesabilitaStatus(true);
        montarTabela(buscarDados());

    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        String numeroNovo = jtxOrdem.getText().trim();
        String nomeProjeto = jtxNome.getText().trim();
        String statusTexto = (String) jcbStatus.getSelectedItem();

        if (numeroNovo.isEmpty() || nomeProjeto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Os campos Número e Nome do Projeto devem ser preenchidos!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Recupera o número original guardado pelo botão Editar
        String numeroOriginal = jtxOrdem.getName();
        if (numeroOriginal == null || numeroOriginal.isEmpty()) {
            numeroOriginal = numeroNovo;
        }

        try {
            // Valida se o usuário mudou o número e se o novo já existe para outra ordem
            if (!numeroNovo.equals(numeroOriginal)) {
                Ordem ordemDuplicada = dao.buscarOrdemPorNumero(numeroNovo);
                if (ordemDuplicada != null) {
                    JOptionPane.showMessageDialog(this, "Erro! O número " + numeroNovo + " já pertence a outra ordem no banco.", "Erro de Duplicidade", JOptionPane.ERROR_MESSAGE);
                    jtxOrdem.requestFocus();
                    return;
                }
            }

            Ordem ordem = new Ordem();
            ordem.setNumeroOrdem(numeroNovo);
            ordem.setNomeProjeto(nomeProjeto);
            ordem.setStatusOrdemEum(enuns.StatusConfirmacaoEum.valueOf(statusTexto));

            // CHAMADA  MÉTODO ATUALIZAR PADRÃO
            dao.atualizar(ordem, numeroOriginal);

            JOptionPane.showMessageDialog(this, "Ordem atualizada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

            // Reset da tela
            jtxOrdem.setName(null);
            limparCamposFocarjtxOrdem();
            montarTabela(buscarDados());

            habilitarBtnCriarBuscar(true);
            btnBuscar.setEnabled(true);
            btnEditar.setEnabled(false);
            btnSalvar.setEnabled(false);
            habilitarTabelaDesabilitaStatus(true);

        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btnSalvarActionPerformed

    private void jScrollPane2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jScrollPane2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jScrollPane2MouseClicked

    private void tblListagemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblListagemMouseClicked
        pegaLinhaSelecionada();

    }//GEN-LAST:event_tblListagemMouseClicked

    private void jcbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcbStatusActionPerformed
        if (btnSalvar.isEnabled()) {
            btnSalvar.requestFocus();

        }
    }//GEN-LAST:event_jcbStatusActionPerformed

    private void tblListagemMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblListagemMousePressed

    }//GEN-LAST:event_tblListagemMousePressed

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed

        if (verificaMudancaDeTela()) {
            MenuFrame tela = new MenuFrame();
            tela.setVisible(true);
            this.dispose();
        } else {
            jtxOrdem.requestFocus();
            removerPrecionamentoBotoes();

        }


    }//GEN-LAST:event_btnMenuActionPerformed

    private void jtxfDataIncialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxfDataIncialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxfDataIncialActionPerformed

    private void btnSalvarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSalvarMouseEntered
        btnSalvar.setBackground(new Color(0, 51, 51));
    }//GEN-LAST:event_btnSalvarMouseEntered

    private void btnSalvarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSalvarMouseExited
        btnSalvar.setBackground(new Color(0, 89, 99));

    }//GEN-LAST:event_btnSalvarMouseExited

    private void btnSalvarMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSalvarMousePressed
        btnSalvar.setBackground(new Color(0, 89, 89));

    }//GEN-LAST:event_btnSalvarMousePressed

    private void btnSalvarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnSalvarKeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            btnSalvar.doClick();
        }

    }//GEN-LAST:event_btnSalvarKeyPressed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;

                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(OrdemFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(OrdemFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(OrdemFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(OrdemFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new OrdemFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Menu;
    private javax.swing.JToggleButton btnBuscar;
    private javax.swing.JToggleButton btnCriar;
    private javax.swing.JToggleButton btnEditar;
    private javax.swing.JToggleButton btnLimpar;
    private javax.swing.JToggleButton btnMenu;
    private javax.swing.JToggleButton btnOperacoes;
    private javax.swing.JToggleButton btnSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JComboBox<String> jcbStatus;
    private javax.swing.JPanel jpBotoesCentro;
    private javax.swing.JPanel jpBranco;
    private javax.swing.JPanel jpCabesalho;
    private javax.swing.JPanel jpFundoAzul;
    private javax.swing.JPanel jpSeparadorAmarelo;
    private javax.swing.JTextField jtxNome;
    private javax.swing.JTextField jtxOrdem;
    private javax.swing.JFormattedTextField jtxfDataIncial;
    private javax.swing.JLabel lblDatInicial;
    private javax.swing.JLabel lblEpresa;
    private javax.swing.JLabel lblNomedoProjeto;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblListagem;
    // End of variables declaration//GEN-END:variables

}
