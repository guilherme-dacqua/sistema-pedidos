package br.univates.barsa.persitencia;

import br.univates.barsa.InvalidEntryException;
import java.sql.SQLException;
import java.util.ArrayList;

public interface IDAO<T,K>
{       
    public void create(T entidade) throws PrimaryKeyException, DataBaseException;
    
    public T read(K primaryKey) throws RecordNotFoundException, DataBaseException, SQLException, InvalidEntryException;
       
    public ArrayList<T> readAll() throws DataBaseException, SQLException, InvalidEntryException, RecordNotFoundException;
    
    public void update(T entidade) throws RecordNotFoundException, DataBaseException;
    
    public void delete(K primaryKey) throws RecordNotFoundException, DataBaseException;
    
}

