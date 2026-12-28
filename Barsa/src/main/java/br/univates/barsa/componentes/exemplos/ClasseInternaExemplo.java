package br.univates.barsa.componentes.exemplos;

import br.univates.barsa.MenuModel;
import br.univates.barsa.Menu;

public class ClasseInternaExemplo
{
    private int x;
    
    public ClasseInternaExemplo()
    {
    }
    
    public void exibir()
    {
        String[] op = { "Cadastrar","Sair" };
        char[] at = { 'c','x' };
        
        Menu m = new Menu(at,op);
        m.setModel( new Model() );
        m.gerarMenu();
        
    }
    
    private class Model extends MenuModel
    {

        @Override
        public void executarOpcao(char op)
        {
            x = 0;
            
        }
        
    }
    
    
    
}
