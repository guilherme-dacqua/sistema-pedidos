package br.univates.sistemapedidos.apresentacao;

import br.univates.barsa.componentes.TableModelAdapter;
import br.univates.sistemapedidos.negocio.Classe;
import java.util.ArrayList;

public class TableModelClasse extends TableModelAdapter{

    private ArrayList<Classe> classes;

    public TableModelClasse(ArrayList<Classe> classes) {
        this.classes = classes;
    }
    
    @Override
    public int getRowCount() {
        return classes.size();
    }

    @Override
    public int getColumnCount() {
        return 2;
    }

    @Override
    public String getColumnName(int columnIndex) {
        String[] colunas = {
          "Id",
          "Nome"
        };
        
        return colunas[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Classe classe = classes.get(rowIndex);
        Object[] colunas = {
            classe.getId(),
            classe.getDescricao()
        };
        
        return colunas[columnIndex];
    }
    
}
