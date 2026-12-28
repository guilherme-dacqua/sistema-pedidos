package br.univates.sistemapedidos.apresentacao;

import br.univates.barsa.componentes.TableModelAdapter;
import br.univates.sistemapedidos.negocio.Pedido;
import java.util.ArrayList;

public class TableModelPedido extends TableModelAdapter {

    private ArrayList<Pedido> pedidos;
    
    public TableModelPedido(ArrayList<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public int getRowCount() {
        return pedidos.size();
    }

    @Override
    public int getColumnCount() {
        // Número;
        // Data;
        // Descrição;
        // Status;
        // Nome do Cliente;
        // Itens.
        
        return 6;
    }

    @Override
    public String getColumnName(int columnIndex) {
        String[] colunas = new String[6];
            colunas[0] = "ID";
            colunas[1] = "Data";
            colunas[2] = "Descrição";
            colunas[3] = "Status";
            colunas[4] = "Cliente";
            colunas[5] = "Valor";
        
        return colunas[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Pedido pedido = pedidos.get(rowIndex);
        
        Object[] valores = {
            pedido.getNumeroPedido(),
            pedido.getDataPedido().toString(),
            pedido.getDescricao(),
            (pedido.isFinalizado() == true) ? "Finalizado" : "Em aberto",
            pedido.getCliente().getNome(),
            pedido.getValorTotalPedido()
        };

        return valores[columnIndex];
    }
    
    public Pedido getPedido(int rowIndex){
        return pedidos.get(rowIndex);
    }
    
}
