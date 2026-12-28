package br.univates.sistemapedidos.persistencia;

import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseConnectionManager;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.PrimaryKeyException;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.negocio.Classe;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClasseDaoPostgres implements IDAO<Classe, Integer>{

    @Override
    public void create(Classe entidade) throws PrimaryKeyException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("INSERT INTO classe VALUES (?, ?);", 
                    entidade.getId(),
                    entidade.getDescricao()
        );
    }

    @Override
    public Classe read(Integer primaryKey) throws RecordNotFoundException, DataBaseException, SQLException, InvalidEntryException {
        Classe classe = null;
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runPreparedQuerySQL("SELECT * FROM classe WHERE id_classe = ?", 
                primaryKey
        );
        if(rs.isBeforeFirst()){
            rs.next();
            int id = rs.getInt("id_classe");
            String descricao = rs.getString("classe");
            
            classe = new Classe(id, descricao);
        } else{
            throw new RecordNotFoundException();
        }
        
        return classe;
    }

    @Override
    public ArrayList<Classe> readAll() throws DataBaseException, SQLException, InvalidEntryException {
        ArrayList<Classe> classes = new ArrayList<>();
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runQuerySQL("SELECT * FROM classe");
        if(rs.isBeforeFirst()){
            rs.next();
            while(!rs.isAfterLast()){
                int id           = rs.getInt("id_classe");
                String descricao = rs.getString("classe");
                Classe classe = new Classe(id, descricao);
                classes.add(classe);
                rs.next();
            }
        }
        
        return classes;
    }

    @Override
    public void update(Classe entidade) throws RecordNotFoundException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("UPDATE classe SET classe = ? WHERE id_classe = ?", 
                entidade.getDescricao(),
                entidade.getId()
        );
    }

    @Override
    public void delete(Integer primaryKey) throws RecordNotFoundException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("DELETE FROM classe WHERE id_classe = ?", 
                primaryKey
        );
    }
    
    public Integer returnLastId() throws SQLException, DataBaseException{
        int id = 0;
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runQuerySQL("SELECT id_classe FROM classe ORDER BY id_classe DESC LIMIT 1");
        if(rs.isBeforeFirst()){
            rs.next();
            id = rs.getInt("id_classe");
        }
        
        return id;
    }
}
