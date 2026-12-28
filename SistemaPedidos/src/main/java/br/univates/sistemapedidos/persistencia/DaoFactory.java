package br.univates.sistemapedidos.persistencia;

import br.univates.barsa.Cpf;
import br.univates.barsa.persitencia.IDAO;
import br.univates.sistemapedidos.negocio.Classe;
import br.univates.sistemapedidos.negocio.Cliente;
import br.univates.sistemapedidos.negocio.Pedido;
import br.univates.sistemapedidos.negocio.Produto;
import br.univates.sistemapedidos.negocio.Usuario;

public class DaoFactory {
    
    public static IDAO<Usuario, String> createUsuarioDao(){
        
        return new UsuarioDaoPostgres();
        
    }
    
    public static IDAO<Cliente, Cpf> createClienteDao(){
        
        return new ClienteDaoPostgres();
        
    }
    
    public static IDAO<Classe, Integer> createClasseDao(){
        
        return new ClasseDaoPostgres();
        
    }
    
    public static IDAO<Produto, Integer> createProdutoDao(){
        
        return new ProdutoDaoPostgres();
        
    }
    
    public static IDAO<Pedido, Integer> createPedidoDao(){
    
        return new PedidoDaoPostgres();
        
    }
    
}
