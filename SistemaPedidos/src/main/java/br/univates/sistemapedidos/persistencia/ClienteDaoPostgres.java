package br.univates.sistemapedidos.persistencia;

import br.univates.barsa.Cpf;
import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseConnectionManager;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.PrimaryKeyException;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.negocio.Cliente;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ClienteDaoPostgres implements IDAO<Cliente, Cpf> {

    @Override
    public void create(Cliente entidade) throws PrimaryKeyException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        var date = Date.valueOf(entidade.getDataNascimento());
        db.runPreparedSQL("INSERT INTO cliente VALUES (?, ?, ?, ?, ?)", 
                entidade.getCpf().getNumeroCpf(),
                entidade.getNome(),
                date,
                entidade.getCidade(),
                entidade.getUf()
        );
    }

    @Override
    public Cliente read(Cpf primaryKey) throws RecordNotFoundException, DataBaseException, SQLException, InvalidEntryException {
        Cliente cliente = null;
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runPreparedQuerySQL("SELECT * FROM cliente WHERE cpf = ?", primaryKey.getNumeroCpf());
        if(!rs.isBeforeFirst()){
            throw new RecordNotFoundException();
        }
        rs.next();
        Cpf cpf                   = new Cpf(rs.getString("cpf"));
        String nome               = rs.getString("nome");
        LocalDate dataNascimento  = rs.getDate("data_nascimento").toLocalDate();
        String cidade             = rs.getString("cidade");
        String uf                 = rs.getString("uf");
        
        cliente = new Cliente(cpf, nome, dataNascimento, cidade, uf);
        
        return cliente;
    }

    @Override
    public ArrayList<Cliente> readAll() throws DataBaseException, SQLException, InvalidEntryException {
        ArrayList<Cliente> clientes = new ArrayList();
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runQuerySQL("SELECT * FROM cliente;");
        if(rs.isBeforeFirst()){
            rs.next();
            while(!rs.isAfterLast()){
                Cpf cpf                   = new Cpf(rs.getString("cpf"));
                String nome               = rs.getString("nome");
                LocalDate dataNascimento  = rs.getDate("data_nascimento").toLocalDate();
                String cidade             = rs.getString("cidade");
                String uf                 = rs.getString("uf");
                
                Cliente cliente = new Cliente(cpf, nome, dataNascimento, cidade, uf);
                clientes.add(cliente);
                rs.next();
            }
        }
        
        return clientes;
    }

    @Override
    public void update(Cliente entidade) throws RecordNotFoundException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("UPDATE cliente SET nome = ?, cidade = ?, uf = ? WHERE cpf = ?", 
                entidade.getNome(),
                entidade.getCidade(),
                entidade.getUf(),
                entidade.getCpf().getNumeroCpf()
            );
    }

    @Override
    public void delete(Cpf primaryKey) throws RecordNotFoundException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("DELETE FROM cliente WHERE cpf = ?", 
                primaryKey.getNumeroCpf()
        );
    }
    
}
