package br.univates.sistemapedidos.apresentacao;

import br.univates.barsa.componentes.TableModelAdapter;
import br.univates.sistemapedidos.negocio.Produto;
import java.util.ArrayList;

public class TableModelProduto extends TableModelAdapter{

    private ArrayList<Produto> produtos;

    public TableModelProduto(ArrayList<Produto> produtos) {
        this.produtos = produtos;
    }

    @Override
    public int getRowCount() {
        return produtos.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public String getColumnName(int columnIndex) {
        String[] colunas = {
            "ID",
            "Classe",
            "Nome",
            "Preço",
            "Estoque"
        };
        
        return colunas[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Produto produto = produtos.get(rowIndex);
        Object[] colunas = {
            produto.getIdProduto(),
            produto.getClasse().getDescricao(),
            produto.getNomeProduto(),
            produto.getPrecoVenda(),
            produto.getQuantEstoque()
        };
        
        return colunas[columnIndex];
    }
    
    public Produto getProduto(int rowIndex){
        return produtos.get(rowIndex);
    }
    
}
