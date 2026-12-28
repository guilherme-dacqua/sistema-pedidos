package br.univates.sistemapedidos.persistencia;

import br.univates.barsa.persitencia.DataBaseConnectionManager;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.PrimaryKeyException;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.negocio.Usuario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UsuarioDaoPostgres implements IDAO<Usuario, String>{

    @Override
    public void create(Usuario entidade) throws PrimaryKeyException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("INSERT INTO usuario VALUES (?, ?, ?, ?)", 
                entidade.getNomeCompleto(),
                entidade.getUsername(),
                entidade.getPasswordHashCode(),
                entidade.getTagList()
        );
    }

    @Override
    public Usuario read(String username) throws RecordNotFoundException, DataBaseException, SQLException {
        Usuario user = null;
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runPreparedQuerySQL("SELECT * FROM usuario WHERE username = ?", username);
        if(!rs.isBeforeFirst()){
            throw new RecordNotFoundException();
        }
        rs.next();
        String nomeCompleto  = rs.getString("nome");
        String username_     = rs.getString("username");
        int passwordHashcode = rs.getInt("password");
        String tagList       = rs.getString("taglist");
        user = new Usuario(nomeCompleto, username_, passwordHashcode, tagList);
        
        return user;
    }

    @Override
    public ArrayList<Usuario> readAll() throws DataBaseException, SQLException {
        ArrayList<Usuario> users = new ArrayList();
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        ResultSet rs = db.runQuerySQL("SELECT * FROM usuario;");
        if(rs.isBeforeFirst()){
            rs.next();
            while(!rs.isAfterLast()){
                String nomeCompleto  = rs.getString("nome");
                String username_     = rs.getString("username");
                int passwordHashcode = rs.getInt("password");
                String tagList       = rs.getString("taglist");
                Usuario user = new Usuario(nomeCompleto, username_, passwordHashcode, tagList);
                users.add(user);
                rs.next();
            }
        }
        
        return users;
    }

    @Override
    public void update(Usuario entidade) throws RecordNotFoundException, DataBaseException {
        DataBaseConnectionManager db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("UPDATE usuario SET nome = ?, taglist = ? WHERE username = ?", 
                entidade.getNomeCompleto(),
                entidade.getTagList(),
                entidade.getUsername()
            );
    }

    @Override
    public void delete(String username) throws RecordNotFoundException, DataBaseException {
        DataBaseConnectionManager db;
        db = new DataBaseConnectionManager(DataBaseConnectionManager.POSTGRESQL, "sistema_pedido", "postgres", "SUA_SENHA");
        db.runPreparedSQL("DELETE FROM usuario WHERE username = ?", username);
    }

}
