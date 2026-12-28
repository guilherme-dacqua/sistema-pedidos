package br.univates.sistemapedidos.apresentacao;

import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.negocio.Cliente;
import br.univates.sistemapedidos.negocio.Pedido;
import br.univates.sistemapedidos.persistencia.DaoFactory;
import java.awt.HeadlessException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class TelaConsultarPedido extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaConsultarPedido.class.getName());
    private IDAO<Pedido, Integer> dao;
    
    /**
     * Creates new form TelaConsultarPedido
     */
    public TelaConsultarPedido(){
        try {
            System.out.println("Sem param");
            initComponents();
            setLocationRelativeTo(this);
            dao = DaoFactory.createPedidoDao();
            tbPedidos.setModel(new TableModelPedido(dao.readAll()));
        } catch (DataBaseException | SQLException | InvalidEntryException ex) {
            JOptionPane.showMessageDialog(null, "Não foi possível buscar os Pedidos\nContate o administrador do sistema.", "Erro", JOptionPane.ERROR_MESSAGE);
            dispose();
        } catch (RecordNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Nenhum Pedido cadastrado!", "Aviso", JOptionPane.WARNING_MESSAGE);
            dispose();
        }
    }
    
    public TelaConsultarPedido(Cliente cliente, LocalDate de, LocalDate ate) {
        try {
            System.out.println("Todos param");
            initComponents();
            setLocationRelativeTo(this);
            dao = DaoFactory.createPedidoDao();
            ArrayList<Pedido> pedidos = dao.readAll();
            ArrayList<Pedido> pedidosFiltrados = new ArrayList<>();
                for(Pedido pedido : pedidos){
                    if(pedido.getCliente().getCpf().equals(cliente.getCpf())){
                        // CPF correspondem.
                        if(!pedido.getDataPedido().isBefore(de) && !pedido.getDataPedido().isAfter(ate)){
                            //Datas correspondem.
                            pedidosFiltrados.add(pedido);
                        }
                    }
                }
            if(!pedidosFiltrados.isEmpty()){
                tbPedidos.setModel(new TableModelPedido(pedidosFiltrados));
            } else{
                JOptionPane.showMessageDialog(null, "Nenhum Pedido encontrado para os Filtros aplicados.", "Aviso", JOptionPane.WARNING_MESSAGE);
                dispose();
            }
        } catch (DataBaseException | SQLException | InvalidEntryException | RecordNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao filtrar os Pedidos\nContate o administrador do sistema.", "Erro", JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }

    public TelaConsultarPedido(Cliente cliente){
        try {
            initComponents();
            System.out.println("Apenas cliente\n");
            setLocationRelativeTo(this);
            dao = DaoFactory.createPedidoDao();
            ArrayList<Pedido> pedidos = dao.readAll();
            ArrayList<Pedido> pedidosFiltrados = new ArrayList<>();
                for(Pedido pedido : pedidos){
                    if(pedido.getCliente().getCpf().equals(cliente.getCpf())){
                        System.out.println("\ncomparacao ok");
                        // CPF correspondem.
                        pedidosFiltrados.add(pedido);
                    }
                }
            if(!pedidosFiltrados.isEmpty()){
                tbPedidos.setModel(new TableModelPedido(pedidosFiltrados));
            } else{
                JOptionPane.showMessageDialog(null, "Nenhum Pedido encontrado para os Filtros aplicados.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (DataBaseException | SQLException | InvalidEntryException | RecordNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao filtrar os Pedidos\nContate o administrador do sistema.", "Erro", JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }
    
    public TelaConsultarPedido(LocalDate de, LocalDate ate){
        try {
            initComponents();
            System.out.println("Apenas datas");
            setLocationRelativeTo(this);
            dao = DaoFactory.createPedidoDao();
            ArrayList<Pedido> pedidos = dao.readAll();
            ArrayList<Pedido> pedidosFiltrados = new ArrayList<>();
                for(Pedido pedido : pedidos){
                    if(!pedido.getDataPedido().isBefore(de) && !pedido.getDataPedido().isAfter(ate)){
                        //Datas correspondem.
                        pedidosFiltrados.add(pedido);
                    }
                }
            if(!pedidosFiltrados.isEmpty()){
                tbPedidos.setModel(new TableModelPedido(pedidosFiltrados));
            } else{
                JOptionPane.showMessageDialog(null, "Nenhum Pedido encontrado para os Filtros aplicados.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (DataBaseException | SQLException | InvalidEntryException | RecordNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao filtrar os Pedidos\nContate o administrador do sistema.", "Erro", JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tbPedidos = new javax.swing.JTable();
        btViewItens = new javax.swing.JButton();
        btCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tbPedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tbPedidos);

        btViewItens.setText("Mostrar Itens");
        btViewItens.addActionListener(this::btViewItensActionPerformed);

        btCancelar.setText("Cancelar");
        btCancelar.addActionListener(this::btCancelarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 571, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btViewItens)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btCancelar)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 397, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btViewItens)
                    .addComponent(btCancelar))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btViewItensActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btViewItensActionPerformed
        
        int linha = tbPedidos.getSelectedRow();
        
        if(linha >= 0){
            TableModelPedido model = (TableModelPedido) tbPedidos.getModel();
            TelaConsultarItens tela = new TelaConsultarItens(model.getPedido(linha).getListaItens());
            tela.setVisible(true);
        } else{
            JOptionPane.showMessageDialog(null, "Selecione o Pedido que deseja visualizar\nos Itens.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
        
    }//GEN-LAST:event_btViewItensActionPerformed

    private void btCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCancelarActionPerformed
        dispose(); 
    }//GEN-LAST:event_btCancelarActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TelaConsultarPedido().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btCancelar;
    private javax.swing.JButton btViewItens;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbPedidos;
    // End of variables declaration//GEN-END:variables
}
