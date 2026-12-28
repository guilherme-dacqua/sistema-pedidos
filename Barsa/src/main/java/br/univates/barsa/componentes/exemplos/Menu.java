package br.univates.barsa.componentes.exemplos;

import br.univates.barsa.Entrada;

public final class Menu // View Layer
{
    private String titulo;
    private char[] atalhos;
    private String[] opcoes;
    private MenuModelNovo model;
    
    public Menu(char[] atalhos, String[] opcoes)
    {
        this.titulo = "MENU";
        this.atalhos = atalhos;
        this.opcoes = opcoes;
    }
    
    public Menu(String[] opcoes)
    {
        this.titulo = "MENU";
        this.atalhos = new char[opcoes.length];
        this.opcoes = opcoes;
        
        for (int i = 1; i <= opcoes.length; i++)
        {
            String ii = i+"";
            atalhos[i] = ii.charAt(0);
        }
    }

    public void setModel(MenuModelNovo execucao)
    {
        if (execucao != null)
        {
            this.model = execucao;
        }
    }
    
    public void setTitulo(String titulo)
    {
        this.titulo = titulo;
    }
    
    
    public MenuModelNovo getExecucao()
    {
        return model;
    }

    public String getTitulo()
    {
        return titulo;
    }
    
    
    public char gerarMenu()
    {
        String menu = titulo+"\n\n";
        for (int i = 0; i < opcoes.length; i++)
        {
            String op = opcoes[i];
            if (op != null)
            {
                menu += "["+atalhos[i]+"] "+op+"\n";
            }
        }
        menu += "\nOpção:\n\n";
        char saida = atalhos[atalhos.length-1];
        
        char op = ' ';
        while (op != saida)
        {
            op = Entrada.leiaChar( menu );
            op = Character.toLowerCase(op);
            model.executarOpcao(op);
        }
        return op;
    }
    
}
