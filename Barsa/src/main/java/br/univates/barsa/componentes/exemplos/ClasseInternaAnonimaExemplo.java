package br.univates.barsa.componentes.exemplos;

public class ClasseInternaAnonimaExemplo
{
    public static void main(String[] args)
    {
        String[] ops = { "Op1","Op2" };
        char[] at = { '1','2' };
        
        Menu m = new Menu(at,ops);
        /*
        MenuModelNovo x = new MenuModelNovo() {
            
            int a = 0;
            int b = 0;
            
            @Override
            public void executarOpcao(char op)
            {
                System.out.println("opção executada");
            }
            
            public int getA()
            {
                return a;
            }
        };
        */
        m.setModel( new MenuModelNovo() {
            
            int a = 0;
            int b = 0;
            
            @Override
            public void executarOpcao(char op)
            {
                System.out.println("opção executada");
            }
            
            public int getA()
            {
                return a;
            }
        } );
        
        
        m.gerarMenu();
    }
    /*
    public class Model implements MenuModelNovo
    {

        @Override
        public void executarOpcao(char op)
        {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
        
    }
    */
}
