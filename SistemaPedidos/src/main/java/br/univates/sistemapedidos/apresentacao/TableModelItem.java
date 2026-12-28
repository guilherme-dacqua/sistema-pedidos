package br.univates.sistemapedidos.apresentacao;

import br.univates.barsa.componentes.TableModelAdapter;
import br.univates.sistemapedidos.negocio.ItemPedido;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class TableModelItem extends TableModelAdapter {

    private ArrayList<ItemPedido> itens;
    
    public TableModelItem(ArrayList<ItemPedido> itens) {
        this.itens = itens;
    }

    @Override
    public int getRowCount() {
        return itens.size();
    }

    @Override
    public int getColumnCount() {
        // Classe;
        // Nome;
        // Quantidade;
        // Preço;
        return 4;
    }

    @Override
    public String getColumnName(int columnIndex) {
        String[] colunas = new String[4];
            colunas[0] = "Classe";
            colunas[1] = "Nome";
            colunas[2] = "Quantidade";
            colunas[3] = "Preço";
        
        return colunas[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ItemPedido item = itens.get(rowIndex);
        
        Object[] valores = {
            item.getProduto().getClasse().getDescricao(),
            item.getProduto().getNomeProduto(),
            item.getQuant(),
            item.getPreco()
        };

        return valores[columnIndex];
    }
    
}
