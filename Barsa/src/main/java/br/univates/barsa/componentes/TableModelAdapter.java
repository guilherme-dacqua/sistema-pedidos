package br.univates.barsa.componentes;

import javax.swing.event.TableModelListener;
import javax.swing.table.TableModel;

public abstract class TableModelAdapter implements TableModel
{

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex)
    {
        return false;
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex)
    {
        return String.class;
    }
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex)
    {
        
    }

    @Override
    public void addTableModelListener(TableModelListener l)
    {
        
    }

    @Override
    public void removeTableModelListener(TableModelListener l)
    {
        
    }
    
}
