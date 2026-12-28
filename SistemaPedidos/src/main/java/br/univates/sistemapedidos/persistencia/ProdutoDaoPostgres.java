package br.univates.sistemapedidos.persistencia;

import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseConnectionManager;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.PrimaryKeyException;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.negocio.Classe;
import br.univates.sistemapedidos.negocio.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutoDaoPostgres implements IDAO<Produto, Integer>{

    @Override
    public void create(Produto entidade) throws PrimaryKeyException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("INSERT INTO produto VALUES (?, ?, ?, ?, ?);", 
                entidade.getIdProduto(),
                entidade.getNomeProduto(),
                entidade.getPrecoVenda(),
                entidade.getQuantEstoque(),
                entidade.getClasse().getId()
        );
    }

    @Override
    public Produto read(Integer primaryKey) throws RecordNotFoundException, DataBaseException, SQLException, InvalidEntryException {
        Produto produto = null;
        IDAO<Classe, Integer> dao = DaoFactory.createClasseDao();
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runPreparedQuerySQL("SELECT * FROM produto WHERE id_produto = ?", primaryKey);
        if(!rs.isBeforeFirst()){
            throw new RecordNotFoundException();
        }
        rs.next();
        int idProduto      = rs.getInt("id_produto");
        String nomeProduto = rs.getString("nome_produto");
        double precoVenda  = rs.getDouble("preco_venda");
        int quantEstoque   = rs.getInt("quant_estoque");
        Classe classe      = dao.read(rs.getInt("id_classe"));
        
        produto = new Produto(idProduto, classe, nomeProduto, precoVenda, quantEstoque);
        
        return produto;
    }

    @Override
    public ArrayList<Produto> readAll() throws DataBaseException, SQLException, InvalidEntryException, RecordNotFoundException {
        ArrayList<Produto> produtos = new ArrayList();
        IDAO<Classe, Integer> dao = DaoFactory.createClasseDao();
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runQuerySQL("SELECT * FROM produto;");
        if(rs.isBeforeFirst()){
            rs.next();
            while(!rs.isAfterLast()){
                int idProduto      = rs.getInt("id_produto");
                String nomeProduto = rs.getString("nome_produto");
                double precoVenda  = rs.getDouble("preco_venda");
                int quantEstoque   = rs.getInt("quant_estoque");
                Classe classe      = dao.read(rs.getInt("id_classe"));

                Produto produto = new Produto(idProduto, classe, nomeProduto, precoVenda, quantEstoque);
                produtos.add(produto);
                rs.next();
            }
        }
        
        return produtos;
    }

    @Override
    public void update(Produto entidade) throws RecordNotFoundException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("UPDATE produto SET nome_produto = ?, preco_venda = ?, quant_estoque = ?, id_classe = ? " +
                          "WHERE id_produto = ?", 
                          entidade.getNomeProduto(),
                          entidade.getPrecoVenda(),
                          entidade.getQuantEstoque(),
                          entidade.getClasse().getId(),
                          entidade.getIdProduto()
            );
    }

    @Override
    public void delete(Integer primaryKey) throws RecordNotFoundException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("DELETE FROM produto WHERE id_produto = ?", 
                           primaryKey
        );
    }
    
}
