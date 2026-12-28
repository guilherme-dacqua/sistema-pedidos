package br.univates.barsa.componentes;

import javax.swing.JTextField;

public class JIntegerField extends JTextField
{

    public JIntegerField()
    {
        this.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                char ch = evt.getKeyChar();
                
                if (!Character.isDigit(ch))
                {
                    evt.consume();
                }
            }
        });
    }
    
    
    public int getInteger()
    {
        int retorno = 0;
        String aux = this.getText();
        if (!aux.isEmpty())
        {
            retorno = Integer.parseInt(aux);
        }
        return retorno;
    }
    
    public void setInteger( int numero )
    {
        this.setText( numero+"" );
    }
    
    
}
