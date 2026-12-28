package br.univates.sistemapedidos.apresentacao;

import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.negocio.Classe;
import br.univates.sistemapedidos.persistencia.DaoFactory;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;

public class ComboBoxModelClasse extends JComboBox<Classe>{

    public ComboBoxModelClasse() {
        super();
    }
    
    public void carregarDados() throws DataBaseException, SQLException, InvalidEntryException, RecordNotFoundException{
        DefaultComboBoxModel<Classe> model = new DefaultComboBoxModel<>();
        IDAO<Classe, Integer> dao = DaoFactory.createClasseDao();
        ArrayList<Classe> classes = dao.readAll();
        for(Classe classe : classes){
            model.addElement(classe);
        }
        this.setModel(model);
    }
    
    public Classe getClasseSelecionada(){
        Classe selecionada = (Classe) this.getSelectedItem();
        return selecionada;
    }
    
    public void setClasseSelecionada(int idClasse){
        for(int i = 0; i < this.getItemCount(); i++){
            Classe classe = this.getItemAt(i);
            if(classe.getId() == idClasse){
                this.setSelectedIndex(i);
                break;
            }
        }
    }
    
}
