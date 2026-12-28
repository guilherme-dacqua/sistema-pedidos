package br.univates.sistemapedidos.apresentacao;

import br.univates.barsa.componentes.TableModelAdapter;
import br.univates.sistemapedidos.negocio.Cliente;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class TableModelCliente extends TableModelAdapter {

    private ArrayList<Cliente> clientes;
    
    public TableModelCliente(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    @Override
    public int getRowCount() {
        return clientes.size();
    }

    @Override
    public int getColumnCount() {
        // CPF;
        // Nome;
        // Data de Nascimento;
        // Cidade;
        // UF;
        return 5;
    }

    @Override
    public String getColumnName(int columnIndex) {
        String[] colunas = new String[5];
            colunas[0] = "CPF";
            colunas[1] = "Nome";
            colunas[2] = "Nascimento";
            colunas[3] = "Cidade";
            colunas[4] = "UF";
        
        return colunas[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Cliente cliente = clientes.get(rowIndex);
        
        String[] valores = {
            cliente.getCpf().getNumeroCpfFormatado(),
            cliente.getNome(),
            cliente.getDataNascimento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")).toString(),
            cliente.getCidade(),
            cliente.getUf()
        };

        return valores[columnIndex];
    }
    
}
