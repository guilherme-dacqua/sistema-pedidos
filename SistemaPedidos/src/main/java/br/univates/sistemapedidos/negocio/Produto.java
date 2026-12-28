package br.univates.sistemapedidos.negocio;

import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.persistencia.DaoFactory;
import java.sql.SQLException;
import java.util.ArrayList;

public class Produto
{
    private int idProduto;
    private Classe classe;
    private String nomeProduto;
    private double precoVenda;
    private int quantEstoque;

    public Produto(int idProduto, Classe classe, String nomeProduto, double precoVenda, int quantEstoque)
    {
        this.idProduto = idProduto;
        this.classe = classe;
        this.nomeProduto = nomeProduto;
        this.precoVenda = precoVenda;
        this.quantEstoque = quantEstoque;
    }
    
    public Produto(Classe classe, String nomeProduto, double precoVenda, int quantEstoque) throws DataBaseException, SQLException, InvalidEntryException, RecordNotFoundException
    {
        this(
            gerarNovoId(),
            classe,
            nomeProduto,
            precoVenda,
            quantEstoque
        );
        this.classe = classe;
        this.nomeProduto = nomeProduto;
        this.precoVenda = precoVenda;
        this.quantEstoque = quantEstoque;
    }

    public int getQuantEstoque()
    {
        return quantEstoque;
    }

    public void setQuantEstoque(int quantEstoque)
    {
        this.quantEstoque = quantEstoque;
    }
    
    public void baixarEstoque(int quantidade) throws StockException{
        if(quantidade > 0){
            if(this.quantEstoque - quantidade < 0){
                throw new StockException("Estoque insuficiente.");
            }

            this.quantEstoque -= quantidade;
        }
    }

    public int getIdProduto()
    {
        return idProduto;
    }

    public void setIdProduto(int idProduto)
    {
        this.idProduto = idProduto;
    }

    public String getNomeProduto()
    {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto)
    {
        this.nomeProduto = nomeProduto;
    }

    public double getPrecoVenda()
    {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda)
    {
        this.precoVenda = precoVenda;
    }

    public Classe getClasse() {
        return classe;
    }

    public void setClasse(Classe classe) {
        this.classe = classe;
    }
    
    private static int gerarNovoId() throws DataBaseException, SQLException, InvalidEntryException, RecordNotFoundException{
        int id = 0;
        
        IDAO<Produto, Integer> dao = DaoFactory.createProdutoDao();
        
        ArrayList<Produto> produtos = dao.readAll();
        
        if(produtos.size() > 0){
            int aux = 0;
            for(Produto produto : produtos){
                if(produto.getIdProduto() > aux){ aux = produto.getIdProduto(); }
            }
            id = aux + 1;
        }
        
        return id;
    }
    
}
