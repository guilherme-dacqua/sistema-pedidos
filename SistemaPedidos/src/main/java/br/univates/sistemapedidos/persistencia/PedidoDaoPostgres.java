package br.univates.sistemapedidos.persistencia;

import br.univates.sistemapedidos.negocio.StockException;
import br.univates.barsa.Cpf;
import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseConnectionManager;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.PrimaryKeyException;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.negocio.Cliente;
import br.univates.sistemapedidos.negocio.ItemPedido;
import br.univates.sistemapedidos.negocio.Pedido;
import br.univates.sistemapedidos.negocio.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class PedidoDaoPostgres implements IDAO<Pedido, Integer>{

    @Override
    public void create(Pedido entidade) throws PrimaryKeyException, DataBaseException{
        
        // 1. Insere o Pedido na tabela pedido.
        // 2. Itera todos os itens da ArrayList (atributo) e insere-os na tabela
        // tem_item.
        
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("INSERT INTO pedido VALUES (?, ?, ?, ?, ?);",
                    entidade.getNumeroPedido(),
                    entidade.getDataPedido(),
                    entidade.getDescricao(),
                    entidade.isFinalizado(),
                    entidade.getCliente().getCpf().getNumeroCpf()
        );
        
        for(ItemPedido item : entidade.getListaItens()){
            db.runPreparedSQL("INSERT INTO tem_item VALUES (?, ?, ?, ?);",
                    item.getPreco(),
                    item.getQuant(),
                    item.getProduto().getIdProduto(),
                    entidade.getNumeroPedido()
            );
        }
    }

    @Override
    public Pedido read(Integer primaryKey) throws RecordNotFoundException, DataBaseException, SQLException, InvalidEntryException {
        
        // 1. Inicializa a variável pedido.
        // 2. Realiza a consulta a tabela pedido e recupera a maioria dos atributos.
        // 3. Resgata os itens do pedido na tabela tem_item.
        // 4. Cria o Pedido.
        
        Pedido pedido = null;
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");

        ResultSet rs_ = db.runPreparedQuerySQL("SELECT * FROM pedido WHERE numero_pedido = ?", primaryKey);

        if (!rs_.isBeforeFirst()) {
            throw new RecordNotFoundException();
        }

        IDAO<Cliente, Cpf> dao_ = DaoFactory.createClienteDao();

        rs_.next();
        int numeroPedido = rs_.getInt("numero_pedido");
        LocalDate dataPedido = rs_.getDate("data_pedido").toLocalDate();
        String descricao = rs_.getString("descricao");
        boolean finalizado = rs_.getBoolean("finalizado");
        Cliente cliente = dao_.read(new Cpf(rs_.getString("id_cliente")));

        ArrayList<ItemPedido> itens = new ArrayList<>();
        ResultSet rs = db.runPreparedQuerySQL("SELECT * FROM tem_item WHERE numero_pedido = ?", primaryKey);

        if (rs.isBeforeFirst()) {
            IDAO<Produto, Integer> dao = DaoFactory.createProdutoDao();
            rs.next();
            while (!rs.isAfterLast()) {
                Produto produto = dao.read(rs.getInt("id_produto"));
                int quant = rs.getInt("quant");
                double preco = rs.getDouble("preco");
                itens.add(new ItemPedido(produto, quant, preco));

                rs.next();
            }
        }

        pedido = new Pedido(numeroPedido, dataPedido, descricao, finalizado, cliente, itens);
        return pedido;
    }

    @Override
    public ArrayList<Pedido> readAll() throws DataBaseException, SQLException, InvalidEntryException, RecordNotFoundException {
        
        // 1. Consulta à tabela pedido.
        // 2. Utiliza o num_pedido e instancia o método read().
        // 3. Seu retorno é armazenado em ArrayList.
        
        ArrayList<Pedido> pedidos = new ArrayList<>();
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runQuerySQL("SELECT * FROM pedido;");
        
        if(rs.isBeforeFirst()){
            rs.next();
            while(!rs.isAfterLast()){
                pedidos.add(this.read(rs.getInt("numero_pedido")));
                rs.next();
            }
        }
        
        return pedidos;
    }

    @Override
    public void update(Pedido entidade) throws RecordNotFoundException, DataBaseException{
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("UPDATE pedido SET data_pedido=?, descricao=?, finalizado=? WHERE numero_pedido = ?;",
                entidade.getDataPedido(),
                entidade.getDescricao(),
                entidade.isFinalizado(),
                entidade.getNumeroPedido()
        );

        db.runPreparedSQL("DELETE FROM tem_item WHERE numero_pedido = ?;", entidade.getNumeroPedido());
        for(ItemPedido item : entidade.getListaItens()){
            db.runPreparedSQL("INSERT INTO tem_item VALUES (?, ?, ?, ?);",
                    item.getPreco(),
                    item.getQuant(),
                    item.getProduto().getIdProduto(),
                    entidade.getNumeroPedido()
            );
        }
        
    }

    @Override
    public void delete(Integer primaryKey) throws RecordNotFoundException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("DELETE FROM tem_item WHERE numero_pedido = ?", primaryKey);
        db.runPreparedSQL("DELETE FROM pedido WHERE numero_pedido = ?", primaryKey);
    }
    
}
