package br.univates.sistemapedidos.negocio;

import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.persistencia.DaoFactory;
import java.sql.SQLException;

public class ItemPedido
{
    private Produto produto;
    private int quant;
    private double preco;

    public ItemPedido(Produto produto, int quant, double preco)
    {
        this.produto = produto;
        this.quant = quant;
        this.preco = preco;
    }

    public double getValorTotalItem()
    {
        return quant*preco;
    }
    
    public double getPreco()
    {
        return preco;
    }

    public void setPreco(double preco)
    {
        this.preco = preco;
    }

    public Produto getProduto()
    {
        return produto;
    }

    public void setProduto(Produto produto)
    {
        this.produto = produto;
    }

    public int getQuant()
    {
        return quant;
    }

    public void setQuant(int quant)
    {
        this.quant = quant;
    }
    
    public boolean validarEstoque() throws RecordNotFoundException, DataBaseException, SQLException, InvalidEntryException{
        boolean valido = true;
        IDAO<Produto, Integer> dao = DaoFactory.createProdutoDao();
        Produto produto = dao.read(this.produto.getIdProduto());
        if(produto.getQuantEstoque() - this.quant < 0){
            valido = false;
        }
        
        return valido;
    }
}
