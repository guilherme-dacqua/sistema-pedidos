package br.univates.sistemapedidos.apresentacao;

import br.univates.barsa.Cpf;
import br.univates.barsa.InvalidEntryException;
import br.univates.barsa.persitencia.DataBaseException;
import br.univates.barsa.persitencia.IDAO;
import br.univates.barsa.persitencia.RecordNotFoundException;
import br.univates.sistemapedidos.negocio.Cliente;
import br.univates.sistemapedidos.persistencia.DaoFactory;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;

public class ComboBoxModelCliente extends JComboBox<Cliente>{

    public ComboBoxModelCliente() {
        super();
    }
    
    public void carregarDados() throws DataBaseException, SQLException, InvalidEntryException, RecordNotFoundException{
        DefaultComboBoxModel<Cliente> model = new DefaultComboBoxModel<>();
        IDAO<Cliente, Cpf> dao = DaoFactory.createClienteDao();
        ArrayList<Cliente> clientes = dao.readAll();
        for(Cliente cliente : clientes){
            model.addElement(cliente);
        }
        this.setModel(model);
    }
    
    public Cliente getClienteSelecionada(){
        Cliente selecionado = (Cliente) this.getSelectedItem();
        return selecionado;
    }
    
}
