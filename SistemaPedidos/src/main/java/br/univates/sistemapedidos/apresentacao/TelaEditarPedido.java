package br.univates.sistemapedidos.apresentacao;

import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.PrimaryKeyException;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.negocio.ItemPedido;
import br.univates.sistemapedidos.negocio.OrderStatusException;
import br.univates.sistemapedidos.negocio.Pedido;
import br.univates.sistemapedidos.negocio.Produto;
import br.univates.sistemapedidos.negocio.StockException;
import java.awt.Color;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class TelaEditarPedido extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaEditarPedido.class.getName());
    private Pedido pedido;
    private Produto produtoSelecionado;
    private ArrayList<ItemPedido> listaItens;

    public TelaEditarPedido() {
        initComponents();
        setLocationRelativeTo(this);
        this.listaItens = new ArrayList<>();
        this.txtCliente.setEditable(false);
        this.txtProduto.setEditable(false);
        atualizarTabelaItens();
    }

    public TelaEditarPedido(Pedido pedido) {
        // Verifica se o pedido é nulo ou já foi finalizado.
        // Atribui valor aos atributos, inicializa e desabilita determinados campos.
        initComponents();
        setLocationRelativeTo(this);
        if (pedido == null || pedido.isFinalizado()) {
            JOptionPane.showMessageDialog(null, "Não é possível editar um Pedido já finalizado!", "Aviso", JOptionPane.WARNING_MESSAGE);
            dispose();
        }
        this.pedido = pedido;
        this.listaItens = new ArrayList<>(pedido.getListaItens());
        this.txtCliente.setEditable(false);
        this.txtProduto.setEditable(false);

        this.txtData.setDate(pedido.getDataPedido());
        this.txtCliente.setText(pedido.getCliente().getNome());
        this.txtDescricao.setText(pedido.getDescricao());
        atualizarTabelaItens();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelTitulo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCliente = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtDescricao = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();
        txtProduto = new javax.swing.JTextField();
        btSelecionarProduto = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtPreco = new br.univates.barsa.componentes.JDoubleField();
        jLabel6 = new javax.swing.JLabel();
        intQuant = new br.univates.barsa.componentes.JIntegerField();
        btAdicionarItem = new javax.swing.JButton();
        btRemoverItem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbItens = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();
        btSalvar = new javax.swing.JButton();
        btFinalizar = new javax.swing.JButton();
        btCancelar = new javax.swing.JButton();
        try {
            txtData = new br.univates.barsa.componentes.JDateField();
        } catch (java.text.ParseException e1) {
            e1.printStackTrace();
        }

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabelTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelTitulo.setText("Edição de Pedidos");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Data:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Cliente:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Descrição:");

        txtDescricao.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtDescricaoFocusGained(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Produto:");

        btSelecionarProduto.setText("Selecionar");
        btSelecionarProduto.addActionListener(this::btSelecionarProdutoActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Preço:");

        txtPreco.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtPrecoFocusGained(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Quantidade:");

        intQuant.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                intQuantFocusGained(evt);
            }
        });

        btAdicionarItem.setText("Adicionar Item");
        btAdicionarItem.addActionListener(this::btAdicionarItemActionPerformed);

        btRemoverItem.setText("Remover Item");
        btRemoverItem.addActionListener(this::btRemoverItemActionPerformed);

        tbItens.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Classe", "Nome", "Quantidade", "Preço"
            }
        ));
        jScrollPane1.setViewportView(tbItens);

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTotal.setText("Total do Pedido: R$ 0,00");

        btSalvar.setText("Salvar");
        btSalvar.addActionListener(this::btSalvarActionPerformed);

        btFinalizar.setText("Finalizar");
        btFinalizar.addActionListener(this::btFinalizarActionPerformed);

        btCancelar.setText("Cancelar");
        btCancelar.addActionListener(this::btCancelarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtData, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCliente))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDescricao))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtProduto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btSelecionarProduto))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(intQuant, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btAdicionarItem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btRemoverItem))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btSalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btFinalizar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btCancelar)))
                .addGap(20, 20, 20))
            .addGroup(layout.createSequentialGroup()
                .addGap(200, 200, 200)
                .addComponent(jLabelTitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabelTitulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtDescricao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btSelecionarProduto))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(intQuant, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btAdicionarItem)
                    .addComponent(btRemoverItem))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotal)
                    .addComponent(btCancelar)
                    .addComponent(btFinalizar)
                    .addComponent(btSalvar))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void atualizarTabelaItens() {
        // Lê a lista de Itens (atributo) e atualiza a mini Tabela.
        // Soma o valor de todos os Itens e exibe em baixo.
        tbItens.setModel(new TableModelItem(this.listaItens));
        double total = 0;
        for (ItemPedido item : this.listaItens) {
            total += item.getValorTotalItem();
        }
        lblTotal.setText("Total do Pedido: R$ " + total);
    }

    private boolean validarDadosPedido() {
        // Verifica os valores informados em Data e Descrição e se foi adicionado ao menos um Produto.
        boolean status = true;

        if (!txtData.isRight()) {
            JOptionPane.showMessageDialog(null, "Digite uma data válida!", "Erro", JOptionPane.ERROR_MESSAGE);
            status = false;
        }
        if (txtDescricao.getText().equals("")) {
            txtDescricao.setBackground(Color.red);
            JOptionPane.showMessageDialog(null, "Digite uma descrição para o Pedido!", "Erro", JOptionPane.ERROR_MESSAGE);
            status = false;
        }
        if (this.listaItens.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Adicione pelo menos um Produto!", "Erro", JOptionPane.ERROR_MESSAGE);
            status = false;
        }

        return status;
    }

    private void btSelecionarProdutoActionPerformed(java.awt.event.ActionEvent evt) {
        // Abre a tela para selecionar o Produto.
        // Após fechar a Tela, busca o Produto selecionado e preenche os campos do Produto.
        // -> o valor inicial para quantidade é 1.
        TelaSelecionarProduto tela = new TelaSelecionarProduto(this, true);
        tela.setVisible(true);
        Produto produto = tela.getProdutoSelecionado();
        if (produto != null) {
            this.produtoSelecionado = produto;
            txtProduto.setText(produto.getNomeProduto());
            txtPreco.setDouble(produto.getPrecoVenda());
            intQuant.setInteger(1);
        }
    }

    private void btAdicionarItemActionPerformed(java.awt.event.ActionEvent evt) {
        // Verifica se um Produto foi selecionado, se o Preço é positivo e se a Quant é diferente de 0.
        // Além disso, verifica se o item já foi adicionado.
        // Se atender todos critérios, a lista de Itens é atualizada e os campos reinicializados.
        boolean adicionar = true;

        if (this.produtoSelecionado == null) {
            JOptionPane.showMessageDialog(null, "Selecione um Produto primeiro!", "Erro", JOptionPane.ERROR_MESSAGE);
            adicionar = false;
        }

        if (txtPreco.getDouble() < 0) {
            txtPreco.setBackground(Color.red);
            JOptionPane.showMessageDialog(null, "O preço não pode ser negativo!", "Erro", JOptionPane.ERROR_MESSAGE);
            adicionar = false;
        }

        if (intQuant.getText().equals("") || intQuant.getInteger() <= 0) {
            intQuant.setBackground(Color.red);
            JOptionPane.showMessageDialog(null, "A quantidade deve ser maior que zero!", "Erro", JOptionPane.ERROR_MESSAGE);
            adicionar = false;
        }

        if (this.produtoSelecionado != null) {
            for (ItemPedido item : this.listaItens) {
                if (item.getProduto().getIdProduto() == this.produtoSelecionado.getIdProduto()) {
                    JOptionPane.showMessageDialog(null, "Este Produto já foi adicionado ao Pedido!\nRemova-o para alterá-lo.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    adicionar = false;
                }
            }
        }

        if (adicionar == true) {
            ItemPedido novoItem = new ItemPedido(this.produtoSelecionado, intQuant.getInteger(), txtPreco.getDouble());
            this.listaItens.add(novoItem);
            atualizarTabelaItens();

            this.produtoSelecionado = null;
            txtProduto.setText("");
            txtPreco.setText("0,00");
            intQuant.setText("");
        }
    }

    private void btRemoverItemActionPerformed(java.awt.event.ActionEvent evt) {
        int linha = tbItens.getSelectedRow();
        if (linha >= 0) {
            this.listaItens.remove(linha);
            atualizarTabelaItens();
        } else {
            JOptionPane.showMessageDialog(null, "Selecione um item na tabela!", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void btSalvarActionPerformed(java.awt.event.ActionEvent evt) {
        // Valida se os campos Data e Descrição foram preenchidos corretamente.
        // Além disso, valida se o Pedido possui ao menos um Produto.
        // Utiliza os métodos da Classe Pedido para atribuir os valores atualizados.
        if (validarDadosPedido()) {
            try {
                this.pedido.setDataPedido(txtData.getDate());
                this.pedido.setDescricao(txtDescricao.getText());
                this.pedido.setListaItens(this.listaItens);
                this.pedido.salvar();
                JOptionPane.showMessageDialog(null, "Pedido salvo!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } catch (StockException ex) {
                JOptionPane.showMessageDialog(null, "Estoque insuficiente para um ou mais produtos!", "Erro", JOptionPane.ERROR_MESSAGE);
            } catch (OrderStatusException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            } catch (DataBaseException | SQLException | InvalidEntryException | RecordNotFoundException | PrimaryKeyException ex) {
                JOptionPane.showMessageDialog(null, "Não foi possível salvar o Pedido.\nContate o administrador do sistema.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void btFinalizarActionPerformed(java.awt.event.ActionEvent evt) {
        // Validações principais.
        // Exibe uma mensagem de confirmação e, logo após, realiza a atribuição dos valores atualizados.
        if (validarDadosPedido()) {
            int opcao = JOptionPane.showConfirmDialog(null,
                    "Deseja mesmo finalizar este Pedido?\nApós finalizado, ele não poderá ser editado ou excluído\ne o estoque dos produtos será baixado.",
                    "Aviso",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (opcao == JOptionPane.OK_OPTION) {
                try {
                    this.pedido.setDataPedido(txtData.getDate());
                    this.pedido.setDescricao(txtDescricao.getText());
                    this.pedido.setListaItens(this.listaItens);
                    this.pedido.finalizar();
                    JOptionPane.showMessageDialog(null, "Pedido finalizado!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } catch (StockException ex) {
                    JOptionPane.showMessageDialog(null, "Estoque insuficiente, revise os Itens do Pedido!", "Erro", JOptionPane.ERROR_MESSAGE);
                } catch (OrderStatusException ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
                } catch (DataBaseException | SQLException | InvalidEntryException | RecordNotFoundException | PrimaryKeyException ex) {
                    JOptionPane.showMessageDialog(null, "Não foi possível finalizar o Pedido.\nContate o administrador do sistema.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void btCancelarActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void txtDescricaoFocusGained(java.awt.event.FocusEvent evt) {
        txtDescricao.setBackground(Color.WHITE);
    }

    private void txtPrecoFocusGained(java.awt.event.FocusEvent evt) {
        txtPreco.setBackground(Color.WHITE);
    }

    private void intQuantFocusGained(java.awt.event.FocusEvent evt) {
        intQuant.setBackground(Color.WHITE);
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new TelaEditarPedido().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btAdicionarItem;
    private javax.swing.JButton btCancelar;
    private javax.swing.JButton btFinalizar;
    private javax.swing.JButton btRemoverItem;
    private javax.swing.JButton btSalvar;
    private javax.swing.JButton btSelecionarProduto;
    private br.univates.barsa.componentes.JIntegerField intQuant;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JTable tbItens;
    private javax.swing.JTextField txtCliente;
    private br.univates.barsa.componentes.JDateField txtData;
    private javax.swing.JTextField txtDescricao;
    private br.univates.barsa.componentes.JDoubleField txtPreco;
    private javax.swing.JTextField txtProduto;
    // End of variables declaration//GEN-END:variables
}