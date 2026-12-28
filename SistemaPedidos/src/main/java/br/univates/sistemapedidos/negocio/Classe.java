package br.univates.sistemapedidos.negocio;

import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.persistencia.DaoFactory;
import java.sql.SQLException;
import java.util.ArrayList;

public class Classe {

    private int id;
    private String descricao;

    public Classe(int id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }
    
    public Classe(String descricao) throws DataBaseException, SQLException, InvalidEntryException, RecordNotFoundException {
        this(
            getNewId(),
            descricao
        );
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    private static int getNewId() throws DataBaseException, SQLException, InvalidEntryException, RecordNotFoundException{
        int id;
        IDAO<Classe, Integer> dao = DaoFactory.createClasseDao();
        ArrayList<Classe> classes = dao.readAll();
        if(classes.size() != 0){
            int aux = 0;
            for(Classe classe : classes){
                if(classe.getId() > aux){
                    aux = classe.getId();
                }
            }
            
            id = aux + 1;
        } else{
            id = 0;
        }

        return id;
    }

    @Override
    public String toString() {
        return this.getDescricao();
    }
    
}
