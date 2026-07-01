/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frames;

import dao.OperacaoDAO;
import dao.OrdemDAO;
import entity.Operacao;
import entity.Ordem;
import enuns.StatusConfirmacaoEum;
import java.awt.Color;
import java.awt.Font;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import util.Resposta;

/**
 *
 * @author Marcelo e Ritthy
 */
public class OperaracaoFrame extends javax.swing.JFrame {

    List<Operacao> lista = new ArrayList<>();
    Resposta resposta;
    OperacaoDAO daoOperacao;
    int ordemIdTranferencia;

    public OperaracaoFrame() {
        initComponents();
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        btnLimparFormulario.doClick();
        jtxOrdem.setText("8800011654");//Para teste Inicial

        util.DesignUtil.aplicarEstilo(btnLimparFormulario);
        util.DesignUtil.aplicarEstilo(btnLimparOpTxtStatus);
        util.DesignUtil.aplicarEstilo(btnAdicionar);
        util.DesignUtil.aplicarEstilo(btnBuscarOrdem);
        util.DesignUtil.aplicarEstilo(btnBuscarOperação);
        util.DesignUtil.aplicarEstilo(btnEditar);

        util.DesignUtil.aplicarEstilo(btnMenu);
        util.DesignUtil.aplicarEstilo(btnOrdem);

    }

    public void removerPrecionamentoBotoes() {

        btnLimparFormulario.setSelected(false);
        btnLimparOpTxtStatus.setSelected(false);
        btnAdicionar.setSelected(false);
        btnBuscarOrdem.setSelected(false);
        btnBuscarOperação.setSelected(false);
        btnEditar.setSelected(false);
        btnSalvar.setSelected(false);

        btnMenu.setSelected(false);
        btnOrdem.setSelected(false);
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
        jcbStatus.setEnabled(estado);
    }

    public void habilitarTxtOp(boolean estado) {
        jtxTxt.setEnabled(estado);
        jtxOperacao.setEnabled(estado);

    }

    public void habilitarBtnAddBuscarOp(boolean estado) {
        btnAdicionar.setEnabled(estado);
        btnBuscarOperação.setEnabled(estado);
    }

    public void limparCamposOpTxtStatus() {
       
        jtxOperacao.setText(null);
        jtxTxt.setText(null);
        jcbStatus.setSelectedItem(null);


    }

    public void limparBloquearCamposFormulario() {

        //Limpeza
        jtxOrdem.setText(null);
        jtxNome.setText(null);
        jtxfDataIncial.setText(null);
        limparCamposOpTxtStatus();
       
        //Ativação
        jtxOrdem.setEnabled(true);
        
        //Bloqueio Campos
        jtxTxt.setEnabled(false);
        jtxOperacao.setEnabled(false);
        jcbStatus.setEnabled(false);
       
        
      

    }

    public void pegaLinhaSelecionada() {

        int linha = tblListagem.getSelectedRow();
        boolean temSelecao = (linha != -1);

        if (!temSelecao) {
            return; // Sai se não houver seleção
        }

        jtxOperacao.setText(tblListagem.getValueAt(linha, 0).toString());
        jtxTxt.setText(tblListagem.getValueAt(linha, 1).toString());
        jtxfDataIncial.setText(tblListagem.getValueAt(linha, 2).toString());
        jcbStatus.setSelectedItem(tblListagem.getValueAt(linha, 3).toString());

        btnEditar.setEnabled(true);
        habilitarBtnAddBuscarOp(false);

    }

    public String formataData(LocalDate data) {

        if (data == null) {
            return "--";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataFormada = data.format(formatter);

        return dataFormada;
    }

    public List<Operacao> buscarDados(int idDaOrdem) {
        if (this.daoOperacao == null) {
            this.daoOperacao = new OperacaoDAO();
        }
        return this.daoOperacao.buscarOperacoesPorOrdemId(idDaOrdem);
    }

    public void montarTabela(List<Operacao> operacoes) {

        tblListagem.setDefaultEditor(Object.class, null);//Bloqueia edição
        tblListagem.setRowHeight(35);

        DefaultTableModel modelo = (DefaultTableModel) tblListagem.getModel();
        modelo.setRowCount(0);//limpa a tabela

        for (Operacao op : operacoes) {

            String txt = op.getTxtBreve();
            String numero = op.getOpNumero();
            String data = "";
            if (op.getDataFinal() != null) {
                data = formataData(op.getDataFinal());
            } else {
                data = "---------------";
            }

            StatusConfirmacaoEum statusEnum = op.getStatusOperacaoEnum();
            String status = statusEnum.name();
            modelo.addRow(new Object[]{
                numero,
                txt,
                data,
                status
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
        Menu = new javax.swing.JPanel();
        btnOrdem = new javax.swing.JToggleButton();
        btnMenu = new javax.swing.JToggleButton();
        jLabel1 = new javax.swing.JLabel();
        jpCabesalho = new javax.swing.JPanel();
        lblEpresa = new javax.swing.JLabel();
        lblOpreacao = new javax.swing.JLabel();
        lblDatInicial = new javax.swing.JLabel();
        jtxOperacao = new javax.swing.JTextField();
        jtxOrdem = new javax.swing.JTextField();
        jtxfDataIncial = new javax.swing.JFormattedTextField();
        jcbStatus = new javax.swing.JComboBox<>();
        btnBuscarOrdem = new javax.swing.JToggleButton();
        jtxNome = new javax.swing.JTextField();
        lblNomedoProjeto1 = new javax.swing.JLabel();
        btnBuscarOperação = new javax.swing.JToggleButton();
        lblTxt1 = new javax.swing.JLabel();
        btnAdicionar = new javax.swing.JToggleButton();
        btnEditar = new javax.swing.JToggleButton();
        btnLimparFormulario = new javax.swing.JToggleButton();
        btnSalvar = new javax.swing.JToggleButton();
        jtxTxt = new javax.swing.JTextField();
        btnLimparOpTxtStatus = new javax.swing.JToggleButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblListagem = new javax.swing.JTable();
        jpSeparadorAmarelo = new javax.swing.JPanel();

        jPasswordField1.setText("jPasswordField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gerenciador de Operações");
        setResizable(false);

        jpFundoAzul.setBackground(new java.awt.Color(192, 208, 217));
        jpFundoAzul.setBorder(javax.swing.BorderFactory.createCompoundBorder(null, javax.swing.BorderFactory.createEmptyBorder(0, 10, 10, 0)));
        jpFundoAzul.setName(""); // NOI18N
        jpFundoAzul.setLayout(new java.awt.GridBagLayout());

        jpBranco.setBackground(new java.awt.Color(255, 254, 254));
        jpBranco.setMaximumSize(new java.awt.Dimension(1200, 800));
        jpBranco.setMinimumSize(new java.awt.Dimension(1200, 800));
        jpBranco.setPreferredSize(new java.awt.Dimension(1200, 780));
        jpBranco.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Menu.setBackground(new java.awt.Color(36, 62, 115));
        Menu.setBorder(javax.swing.BorderFactory.createCompoundBorder(null, javax.swing.BorderFactory.createEmptyBorder(5, 10, 10, 5)));
        Menu.setMaximumSize(new java.awt.Dimension(1200, 110));
        Menu.setMinimumSize(new java.awt.Dimension(1200, 110));
        Menu.setPreferredSize(new java.awt.Dimension(1200, 110));

        btnOrdem.setBackground(new java.awt.Color(2, 78, 115));
        btnOrdem.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnOrdem.setForeground(new java.awt.Color(242, 242, 242));
        btnOrdem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/setaDireita.png"))); // NOI18N
        btnOrdem.setMnemonic('O');
        btnOrdem.setText("Ordem");
        btnOrdem.setToolTipText("Seguir para tela de Ordens");
        btnOrdem.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        btnOrdem.setIconTextGap(10);
        btnOrdem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdemActionPerformed(evt);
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
        jLabel1.setText("Gerenciador de Operações");

        javax.swing.GroupLayout MenuLayout = new javax.swing.GroupLayout(Menu);
        Menu.setLayout(MenuLayout);
        MenuLayout.setHorizontalGroup(
            MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MenuLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(192, 192, 192)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );
        MenuLayout.setVerticalGroup(
            MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MenuLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(MenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnOrdem, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnOrdem.getAccessibleContext().setAccessibleDescription("Abre a tela de controle de operações e etapas dos processos.");
        btnMenu.getAccessibleContext().setAccessibleDescription("Acesso ao Menu");

        jpBranco.add(Menu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1216, -1));

        jpCabesalho.setBackground(new java.awt.Color(255, 255, 255));
        jpCabesalho.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblEpresa.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblEpresa.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblEpresa.setText("Ordem Nº :");
        lblEpresa.setAlignmentY(0.0F);
        jpCabesalho.add(lblEpresa, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, 110, 49));

        lblOpreacao.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblOpreacao.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblOpreacao.setText("Operação Nº:");
        lblOpreacao.setAlignmentY(0.0F);
        jpCabesalho.add(lblOpreacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 170, 49));

        lblDatInicial.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblDatInicial.setText("Data Inicial:");
        lblDatInicial.setAlignmentY(0.0F);
        jpCabesalho.add(lblDatInicial, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 0, -1, 49));

        jtxOperacao.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jtxOperacao.setToolTipText("\"Digitar número da Operação\"");
        jtxOperacao.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jtxOperacao.setMaximumSize(new java.awt.Dimension(186, 26));
        jtxOperacao.setMinimumSize(new java.awt.Dimension(186, 26));
        jtxOperacao.setPreferredSize(new java.awt.Dimension(186, 44));
        jtxOperacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxOperacaoActionPerformed(evt);
            }
        });
        jpCabesalho.add(jtxOperacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 180, 180, 44));
        jtxOperacao.getAccessibleContext().setAccessibleName("Nome do projeto");
        jtxOperacao.getAccessibleContext().setAccessibleDescription("Informe o nome identificador do projeto ou serviço a ser realizado.");

        jtxOrdem.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jtxOrdem.setToolTipText("\"Digite o número da ordem\"");
        jtxOrdem.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jtxOrdem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxOrdemActionPerformed(evt);
            }
        });
        jpCabesalho.add(jtxOrdem, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 367, 44));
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
        jpCabesalho.add(jtxfDataIncial, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 0, -1, 44));
        jtxfDataIncial.setEditable(false);
        jtxfDataIncial.getAccessibleContext().setAccessibleName("Data de abertura automática");
        jtxfDataIncial.getAccessibleContext().setAccessibleDescription("Este campo é preenchido automaticamente pelo sistema com a data atual e não permite edição.");

        jcbStatus.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        jcbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ANDAMENTO", "CANCELADO", "CONCLUIDO" }));
        jcbStatus.setToolTipText("Mudar status da Operação");
        jcbStatus.setMaximumSize(new java.awt.Dimension(186, 42));
        jcbStatus.setMinimumSize(new java.awt.Dimension(186, 42));
        jcbStatus.setPreferredSize(new java.awt.Dimension(186, 42));
        jcbStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcbStatusActionPerformed(evt);
            }
        });
        jpCabesalho.add(jcbStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 250, -1, 44));
        jcbStatus.getAccessibleContext().setAccessibleName("Status da Operação");
        jcbStatus.getAccessibleContext().setAccessibleDescription("Selecione a situação atual da ordem: ANDAMENTO, CONCLUÍDO ou CANCELADO..");

        btnBuscarOrdem.setBackground(new java.awt.Color(22, 71, 115));
        btnBuscarOrdem.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnBuscarOrdem.setForeground(new java.awt.Color(242, 242, 242));
        btnBuscarOrdem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/lupa.png"))); // NOI18N
        btnBuscarOrdem.setMnemonic('B');
        btnBuscarOrdem.setText("Buscar");
        btnBuscarOrdem.setToolTipText("\"Pesquisar ordem\"");
        btnBuscarOrdem.setMaximumSize(new java.awt.Dimension(140, 41));
        btnBuscarOrdem.setMinimumSize(new java.awt.Dimension(140, 41));
        btnBuscarOrdem.setPreferredSize(new java.awt.Dimension(140, 41));
        btnBuscarOrdem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarOrdemActionPerformed(evt);
            }
        });
        jpCabesalho.add(btnBuscarOrdem, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 0, 140, -1));
        btnBuscarOrdem.getAccessibleContext().setAccessibleDescription("\"Localiza e exibe na tela os dados referentes ao número da ordem informado.\"");

        jtxNome.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jtxNome.setToolTipText("\"Título ou nome do projeto\"");
        jtxNome.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jtxNome.setEnabled(false);
        jtxNome.setMaximumSize(new java.awt.Dimension(186, 26));
        jtxNome.setMinimumSize(new java.awt.Dimension(186, 26));
        jtxNome.setPreferredSize(new java.awt.Dimension(186, 26));
        jtxNome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxNomeActionPerformed(evt);
            }
        });
        jpCabesalho.add(jtxNome, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 60, 367, 44));
        jtxNome.getAccessibleContext().setAccessibleName("Nome do Projeto");

        lblNomedoProjeto1.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblNomedoProjeto1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblNomedoProjeto1.setText("Nome do Projeto :");
        lblNomedoProjeto1.setAlignmentY(0.0F);
        jpCabesalho.add(lblNomedoProjeto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 180, 49));

        btnBuscarOperação.setBackground(new java.awt.Color(22, 71, 115));
        btnBuscarOperação.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnBuscarOperação.setForeground(new java.awt.Color(242, 242, 242));
        btnBuscarOperação.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/lupa.png"))); // NOI18N
        btnBuscarOperação.setMnemonic('B');
        btnBuscarOperação.setText("Buscar");
        btnBuscarOperação.setToolTipText("\"Pesquisar operação\"");
        btnBuscarOperação.setMaximumSize(new java.awt.Dimension(140, 41));
        btnBuscarOperação.setMinimumSize(new java.awt.Dimension(140, 41));
        btnBuscarOperação.setPreferredSize(new java.awt.Dimension(140, 41));
        btnBuscarOperação.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarOperaçãoActionPerformed(evt);
            }
        });
        jpCabesalho.add(btnBuscarOperação, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 180, 140, -1));

        lblTxt1.setFont(new java.awt.Font("Arial", 1, 20)); // NOI18N
        lblTxt1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTxt1.setText("Txt:");
        lblTxt1.setAlignmentY(0.0F);
        jpCabesalho.add(lblTxt1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 120, 50, 49));

        btnAdicionar.setBackground(new java.awt.Color(22, 71, 115));
        btnAdicionar.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnAdicionar.setForeground(new java.awt.Color(242, 242, 242));
        btnAdicionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/mais.png"))); // NOI18N
        btnAdicionar.setMnemonic('c');
        btnAdicionar.setText("Add");
        btnAdicionar.setToolTipText("\"Adicionar nova Operação\"");
        btnAdicionar.setMaximumSize(new java.awt.Dimension(140, 41));
        btnAdicionar.setMinimumSize(new java.awt.Dimension(140, 41));
        btnAdicionar.setPreferredSize(new java.awt.Dimension(140, 41));
        btnAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarActionPerformed(evt);
            }
        });
        jpCabesalho.add(btnAdicionar, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 120, -1, -1));
        btnAdicionar.getAccessibleContext().setAccessibleDescription("\"Registra operações na ordem\"");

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
        jpCabesalho.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 180, -1, -1));
        btnEditar.getAccessibleContext().setAccessibleDescription("Habilita a edição dos campos para atualizar as informações da ordem de serviço escolhida.\"");

        btnLimparFormulario.setBackground(new java.awt.Color(22, 71, 115));
        btnLimparFormulario.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnLimparFormulario.setForeground(new java.awt.Color(242, 242, 242));
        btnLimparFormulario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/limpar.png"))); // NOI18N
        btnLimparFormulario.setMnemonic('L');
        btnLimparFormulario.setText("Limpar ");
        btnLimparFormulario.setToolTipText("\"Limpar formulário completo\"");
        btnLimparFormulario.setActionCommand("Limpar");
        btnLimparFormulario.setMaximumSize(new java.awt.Dimension(140, 41));
        btnLimparFormulario.setMinimumSize(new java.awt.Dimension(140, 41));
        btnLimparFormulario.setPreferredSize(new java.awt.Dimension(140, 41));
        btnLimparFormulario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparFormularioActionPerformed(evt);
            }
        });
        jpCabesalho.add(btnLimparFormulario, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 60, -1, -1));
        btnLimparFormulario.getAccessibleContext().setAccessibleDescription("\"Apaga todos os textos digitados nos campos para iniciar um novo preenchimento.\"");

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
        jpCabesalho.add(btnSalvar, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 250, -1, -1));
        btnSalvar.getAccessibleContext().setAccessibleDescription("Grava permanentemente no sistema as modificações feitas na ordem de serviço atual.");

        jtxTxt.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jtxTxt.setToolTipText("\"Adicionar descrição da Operação\"");
        jtxTxt.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jtxTxt.setMaximumSize(new java.awt.Dimension(186, 26));
        jtxTxt.setMinimumSize(new java.awt.Dimension(186, 26));
        jtxTxt.setPreferredSize(new java.awt.Dimension(186, 26));
        jtxTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxTxtActionPerformed(evt);
            }
        });
        jpCabesalho.add(jtxTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 120, 367, 44));

        btnLimparOpTxtStatus.setBackground(new java.awt.Color(22, 71, 115));
        btnLimparOpTxtStatus.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        btnLimparOpTxtStatus.setForeground(new java.awt.Color(242, 242, 242));
        btnLimparOpTxtStatus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/limpar.png"))); // NOI18N
        btnLimparOpTxtStatus.setMnemonic('L');
        btnLimparOpTxtStatus.setText("Limpar ");
        btnLimparOpTxtStatus.setToolTipText("\"Limpar Ordem e Txt\"");
        btnLimparOpTxtStatus.setActionCommand("Limpar");
        btnLimparOpTxtStatus.setMaximumSize(new java.awt.Dimension(140, 41));
        btnLimparOpTxtStatus.setMinimumSize(new java.awt.Dimension(140, 41));
        btnLimparOpTxtStatus.setPreferredSize(new java.awt.Dimension(140, 41));
        btnLimparOpTxtStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparOpTxtStatusActionPerformed(evt);
            }
        });
        jpCabesalho.add(btnLimparOpTxtStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 250, -1, -1));

        jpBranco.add(jpCabesalho, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 130, -1, -1));

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setBorder(javax.swing.BorderFactory.createTitledBorder("Lista de Operações"));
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
                "Operação", "Texto Descritivo", "Data Final", "Status"
            }
        ));
        jScrollPane2.setViewportView(tblListagem);
        if (tblListagem.getColumnModel().getColumnCount() > 0) {
            tblListagem.getColumnModel().getColumn(2).setResizable(false);
            tblListagem.getColumnModel().getColumn(3).setResizable(false);
        }
        tblListagem.getTableHeader().setFont(new Font("Arial" ,Font.CENTER_BASELINE,20));

        jpBranco.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(47, 476, 1130, 348));
        jScrollPane2.getAccessibleContext().setAccessibleDescription("Exibe o número da ordem, nome do projeto, data e status das ordens cadastradas.");

        jpSeparadorAmarelo.setBackground(new java.awt.Color(243, 192, 103));

        javax.swing.GroupLayout jpSeparadorAmareloLayout = new javax.swing.GroupLayout(jpSeparadorAmarelo);
        jpSeparadorAmarelo.setLayout(jpSeparadorAmareloLayout);
        jpSeparadorAmareloLayout.setHorizontalGroup(
            jpSeparadorAmareloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jpSeparadorAmareloLayout.setVerticalGroup(
            jpSeparadorAmareloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        jpBranco.add(jpSeparadorAmarelo, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 444, 1127, 10));

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 16;
        gridBagConstraints.ipady = 41;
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
            .addComponent(jpFundoAzul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jtxOperacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxOperacaoActionPerformed
        btnBuscarOrdem.requestFocus();

    }//GEN-LAST:event_jtxOperacaoActionPerformed

    private void jtxOrdemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxOrdemActionPerformed
        btnBuscarOperação.requestFocus();
    }//GEN-LAST:event_jtxOrdemActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        removerPrecionamentoBotoes();
        btnSalvar.setEnabled(true);

        jtxTxt.setEnabled(true);
        jcbStatus.setEnabled(true);

        jtxOperacao.requestFocus();
        
        btnEditar.setEnabled(false);


    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnOrdemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdemActionPerformed
        
        removerPrecionamentoBotoes();
        if (verificaMudancaDeTela()) {
            OrdemFrame tela = new OrdemFrame();
            tela.setVisible(true);
            this.dispose();
            //Tela disponivel apenas nível Adm - verificação Db
        } else {
            jtxOrdem.requestFocus();
            

        }

    }//GEN-LAST:event_btnOrdemActionPerformed

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarActionPerformed
        removerPrecionamentoBotoes();

        String txtOp = jtxTxt.getText().trim();

        if (txtOp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o campo Txt antes de adicionar!",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            Operacao novaOperacao = new Operacao();
            novaOperacao.setTxtBreve(txtOp);

            novaOperacao.setOrdemId(this.ordemIdTranferencia);

            // Garante que o DAO está instanciado na memória
            if (this.daoOperacao == null) {
                this.daoOperacao = new OperacaoDAO();
            }

            this.daoOperacao.adicionarOperacao(novaOperacao);

            JOptionPane.showMessageDialog(this, "Nova operação adicionada com sucesso!",
                    "Sucesso", JOptionPane.INFORMATION_MESSAGE);

            
            this.lista = buscarDados(this.ordemIdTranferencia);
            montarTabela(this.lista);

            limparCamposOpTxtStatus();

        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar a operação: "
                    + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_btnAdicionarActionPerformed

    private void btnBuscarOrdemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarOrdemActionPerformed
        removerPrecionamentoBotoes();
        
        String numeroOrdemTela = jtxOrdem.getText().trim();
        if (numeroOrdemTela.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o número da ordem!",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Garante a inicialização segura do DAO de operações
            if (this.daoOperacao == null) {
                this.daoOperacao = new OperacaoDAO();
            }

            //Criando obj para pegar  id
            OrdemDAO ordemDao = new OrdemDAO();
            Ordem ordemEncontrada = ordemDao.buscarPorNumero(numeroOrdemTela);

            if (ordemEncontrada == null) {
                JOptionPane.showMessageDialog(this, "Ordem não existe no sistema!",
                        "Erro", JOptionPane.ERROR_MESSAGE);
                jtxNome.setText("");
                
                return; 
            }

            //Guardando ordemId na memória
            this.ordemIdTranferencia = ordemEncontrada.getId();
            
            jtxNome.setText(ordemEncontrada.getNomeProjeto());
            jtxOrdem.setName(String.valueOf(ordemEncontrada.getId()));
            String data = formataData(ordemEncontrada.getDataInicio());
            jtxfDataIncial.setText(data);
           
            this.lista = buscarDados(ordemEncontrada.getId());

            jtxOrdem.setEnabled(false);
            montarTabela(this.lista);
            
            habilitarBtnAddBuscarOp(true);

            if (this.lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ordem sem Operações cadastradas! ",
                        "Informação", JOptionPane.INFORMATION_MESSAGE);
                
                jtxTxt.setEnabled(true);

                btnBuscarOrdem.setEnabled(false);
                return;
            }
           
            btnBuscarOrdem.setEnabled(false);
            btnBuscarOperação.setEnabled(true);
            btnLimparOpTxtStatus.setEnabled(true);
            
            jtxTxt.setEnabled(true);
            jtxOperacao.setEnabled(true);

        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao realizar a busca: "
                    + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            removerPrecionamentoBotoes();
        }
    }//GEN-LAST:event_btnBuscarOrdemActionPerformed

    private void btnLimparFormularioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparFormularioActionPerformed

        removerPrecionamentoBotoes();      
        limparBloquearCamposFormulario();      
       
        //Configuração de Limpeza Botões
        btnEditar.setEnabled(false);
        btnSalvar.setEnabled(false);
        btnAdicionar.setEnabled(false);
        btnLimparOpTxtStatus.setEnabled(false);
        btnBuscarOperação.setEnabled(false);
        btnBuscarOrdem.setEnabled(true);
        
        jtxOrdem.requestFocus();
        
        //Limpeza da Tabela
        lista.clear();
        montarTabela(lista);
        
        


    }//GEN-LAST:event_btnLimparFormularioActionPerformed

    private void jScrollPane2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jScrollPane2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jScrollPane2MouseClicked

    private void jcbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcbStatusActionPerformed
        if (btnSalvar.isEnabled()) {
            btnSalvar.requestFocus();

        }
    }//GEN-LAST:event_jcbStatusActionPerformed

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed

        removerPrecionamentoBotoes();
        if (verificaMudancaDeTela()) {
            MenuFrame tela = new MenuFrame();
            tela.setVisible(true);
            this.dispose();
            //Tela disponivel apenas nível Adm - verificação Db
        } else {
            jtxOrdem.requestFocus();
            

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

    private void jtxNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxNomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxNomeActionPerformed

    private void btnBuscarOperaçãoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarOperaçãoActionPerformed
        removerPrecionamentoBotoes();
        String numeroOpTela = jtxOperacao.getText().trim();

        if (numeroOpTela.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o número da operação para buscar!",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            if (this.daoOperacao == null) {
                this.daoOperacao = new OperacaoDAO();
            }
 
            Operacao opEncontrada = 
                    daoOperacao.buscarOperacaoPorNumeroEOrdem(numeroOpTela, this.ordemIdTranferencia);

           
            if (opEncontrada == null) {
                JOptionPane.showMessageDialog(this,
                        "A operação nº " + numeroOpTela
                        + " não existe para esta Ordem!",
                        "Operação Não Encontrada",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }

            
            if (opEncontrada.getStatusOperacaoEnum() != null) {
                String status = opEncontrada.getStatusOperacaoEnum().name();
                jcbStatus.setSelectedItem(status);
            }
            
            
            jtxTxt.setText(opEncontrada.getTxtBreve());
         
            jtxTxt.setEnabled(false);
            jtxOperacao.setEnabled(false);
            
            btnAdicionar.setEnabled(false);
            btnEditar.setEnabled(true);
            btnBuscarOperação.setEnabled(false);
            btnLimparFormulario.setEnabled(false);

            lista.clear();
            lista.add(opEncontrada);
            montarTabela(lista);

        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao realizar a busca: "
                    + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_btnBuscarOperaçãoActionPerformed

    private void jtxTxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxTxtActionPerformed
        btnAdicionar.requestFocus();
    }//GEN-LAST:event_jtxTxtActionPerformed

    private void btnLimparOpTxtStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparOpTxtStatusActionPerformed
        removerPrecionamentoBotoes();
        limparCamposOpTxtStatus();
        habilitarBtnAddBuscarOp(true);

        jtxTxt.requestFocus();
        
        jtxTxt.setEnabled(true);
        jtxOperacao.setEnabled(true);
        jcbStatus.setEnabled(false);
        
        btnEditar.setEnabled(false);
        btnLimparFormulario.setEnabled(false);
      
        this.lista = buscarDados(ordemIdTranferencia);
        montarTabela(this.lista);

        if (btnSalvar.isEnabled()) {
            JOptionPane.showMessageDialog(null, "Dados não Salvos! ");
            btnSalvar.setEnabled(false);

        }


    }//GEN-LAST:event_btnLimparOpTxtStatusActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        removerPrecionamentoBotoes();

        String numOp = jtxOperacao.getText().trim();
        String txtOp = jtxTxt.getText().trim();

        if (numOp.isEmpty() || txtOp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Busque uma operação e preencha a descrição antes de salvar!",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (jcbStatus.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecione um status válido!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String statusSelecionado = jcbStatus.getSelectedItem().toString();

        try {
            Operacao opEditada = new Operacao();

            opEditada.setId(opEditada.getId());
            opEditada.setOrdemId(this.ordemIdTranferencia);
            opEditada.setOpNumero(numOp);
            opEditada.setTxtBreve(txtOp);
            
            opEditada.atualizarStatusData(statusSelecionado);

            if (this.daoOperacao == null) {
                this.daoOperacao = new OperacaoDAO();
            }
            this.daoOperacao.atualizarOperacao(opEditada);

            JOptionPane.showMessageDialog(this, "Operação " + numOp + " atualizada com sucesso!",
                    "Sucesso", JOptionPane.INFORMATION_MESSAGE);

            
            limparCamposOpTxtStatus();
            jtxOperacao.setEnabled(true);
            jcbStatus.setEnabled(false);
            
            btnAdicionar.setEnabled(true);
            btnBuscarOperação.setEnabled(true);
            btnSalvar.setEnabled(false);
            
            this.lista.clear();
            this.lista = buscarDados(this.ordemIdTranferencia);
            montarTabela(this.lista);


        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar alterações da operação: "
                    + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);

        }
    }//GEN-LAST:event_btnSalvarActionPerformed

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
            java.util.logging.Logger.getLogger(OperaracaoFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(OperaracaoFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(OperaracaoFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(OperaracaoFrame.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold
        //</editor-fold>
        //</editor-fold
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new OperaracaoFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Menu;
    private javax.swing.JToggleButton btnAdicionar;
    private javax.swing.JToggleButton btnBuscarOperação;
    private javax.swing.JToggleButton btnBuscarOrdem;
    private javax.swing.JToggleButton btnEditar;
    private javax.swing.JToggleButton btnLimparFormulario;
    private javax.swing.JToggleButton btnLimparOpTxtStatus;
    private javax.swing.JToggleButton btnMenu;
    private javax.swing.JToggleButton btnOrdem;
    private javax.swing.JToggleButton btnSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JComboBox<String> jcbStatus;
    private javax.swing.JPanel jpBranco;
    private javax.swing.JPanel jpCabesalho;
    private javax.swing.JPanel jpFundoAzul;
    private javax.swing.JPanel jpSeparadorAmarelo;
    private javax.swing.JTextField jtxNome;
    private javax.swing.JTextField jtxOperacao;
    private javax.swing.JTextField jtxOrdem;
    private javax.swing.JTextField jtxTxt;
    private javax.swing.JFormattedTextField jtxfDataIncial;
    private javax.swing.JLabel lblDatInicial;
    private javax.swing.JLabel lblEpresa;
    private javax.swing.JLabel lblNomedoProjeto1;
    private javax.swing.JLabel lblOpreacao;
    private javax.swing.JLabel lblTxt1;
    private javax.swing.JTable tblListagem;
    // End of variables declaration//GEN-END:variables

}
