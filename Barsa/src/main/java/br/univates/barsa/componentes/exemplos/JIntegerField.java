package br.univates.barsa.componentes.exemplos;

import javax.swing.JTextField;

public class JIntegerField extends JTextField
{

    public JIntegerField()
    {
        this.addKeyListener(new java.awt.event.KeyAdapter()
        {
            public void keyTyped(java.awt.event.KeyEvent evt)
            {
                char key = evt.getKeyChar();
                if (!Character.isDigit(key))
                {
                    evt.consume();
                }
            }
        });
    }
    
    public void setInt( int numero )
    {
        this.setText( numero+"" );
    }
    
    public int getInt()
    {
        int numero = 0;
        String x = this.getText();
        if (!x.isEmpty())
        {
            numero = Integer.parseInt(x);
        }
        return numero;
    }
    
    
    
}
