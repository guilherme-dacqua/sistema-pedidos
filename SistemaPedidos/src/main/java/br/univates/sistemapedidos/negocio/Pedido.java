package br.univates.sistemapedidos.negocio;

import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.PrimaryKeyException;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.persistencia.DaoFactory;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class Pedido
{
    private int numeroPedido;
    private LocalDate dataPedido;
    private String descricao;
    private boolean finalizado;
    private Cliente cliente;
    private ArrayList<ItemPedido> listaItens;

    public Pedido(int numeroPedido, LocalDate dataPedido, String descricao, boolean finalizado, Cliente cliente, ArrayList<ItemPedido> listaItens) {
        this.numeroPedido = numeroPedido;
        this.dataPedido = dataPedido;
        this.descricao = descricao;
        this.finalizado = finalizado;
        this.cliente = cliente;
        this.listaItens = listaItens;
    }

    public Pedido(LocalDate dataPedido, String descricao, boolean finalizado, Cliente cliente, ArrayList<ItemPedido> listaItens) throws RecordNotFoundException, InvalidEntryException, SQLException, DataBaseException {
        this(
            getNewId(),
            dataPedido,
            descricao,
            finalizado,
            cliente,
            listaItens
        );
    }

    public double getValorTotalPedido()
    {
        double valor = 0;
        for (ItemPedido item: listaItens)
        {
            valor += item.getValorTotalItem();
        }
        return valor;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<ItemPedido> getListaItens() {
        return listaItens;
    }

    public void setDataPedido(LocalDate dataPedido) {
        this.dataPedido = dataPedido;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setListaItens(ArrayList<ItemPedido> listaItens) {
        this.listaItens = listaItens;
    }
    
    public ArrayList<ItemPedido> verificarItens() throws RecordNotFoundException, DataBaseException, SQLException, InvalidEntryException{
        ArrayList<ItemPedido> criticasEstoque = new ArrayList<>();
        for(ItemPedido item : this.listaItens){
            if(item.validarEstoque() == false){
                criticasEstoque.add(item);
            }
        }
        
        return criticasEstoque;
    }
    
    public void finalizar() throws OrderStatusException, StockException, RecordNotFoundException, DataBaseException, SQLException, InvalidEntryException, PrimaryKeyException{
        if(this.isFinalizado() == true){
            throw new OrderStatusException("O Pedido já foi finalizado.");
        }
        
        if(!this.verificarItens().isEmpty()){
            throw new StockException();
        }
        
        this.finalizado = true;
        
        IDAO<Pedido, Integer> dao = DaoFactory.createPedidoDao();
        try{
            dao.read(this.numeroPedido);
            dao.update(this);
        } catch(RecordNotFoundException ex){
            dao.create(this);
        }
        
        IDAO<Produto, Integer> dao_ = DaoFactory.createProdutoDao();
        for(ItemPedido item : this.listaItens){
            Produto produto = dao_.read(item.getProduto().getIdProduto());
            produto.baixarEstoque(item.getQuant());
            item.setProduto(produto);
            dao_.update(produto);
        }
    }
    
    public void salvar() throws RecordNotFoundException, DataBaseException, SQLException, InvalidEntryException, PrimaryKeyException {
        if(this.isFinalizado() == true){
            throw new OrderStatusException("O Pedido já foi finalizado.");
        }
        
        if(!this.verificarItens().isEmpty()){
            throw new StockException();
        }
        
        IDAO<Pedido, Integer> dao = DaoFactory.createPedidoDao();
        try{
            dao.read(this.numeroPedido);
            dao.update(this);
        } catch(RecordNotFoundException ex){
            dao.create(this);
        }
        
    }
    
    private static int getNewId() throws RecordNotFoundException, InvalidEntryException, SQLException, DataBaseException{
        IDAO<Pedido, Integer> dao = DaoFactory.createPedidoDao();
        ArrayList<Pedido> pedidos = dao.readAll();
        int id  = 0;
        int aux = 0;
        if(!pedidos.isEmpty()){
            for(Pedido pedido : pedidos){
                if(pedido.getNumeroPedido() > aux){
                    aux = pedido.getNumeroPedido();
                }
                id = aux + 1;
            }
        }
                
        return id;
    }
}
