package br.univates.barsa.componentes;

import br.univates.barsa.Cpf;
import br.univates.barsa.Util;
import br.univates.barsa.InvalidEntryException;
import java.awt.Color;
import java.text.ParseException;
import javax.swing.JFormattedTextField;

public class JCpfField extends JFormattedTextField
{

    private boolean right;
    
    public JCpfField() throws ParseException
    {
        right = false;
        this.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("###.###.###-##")));
        this.addFocusListener(new java.awt.event.FocusAdapter()
        {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt)
            {
                setBackground( Color.WHITE );
                right = false;
            }
            
            @Override
            public void focusLost(java.awt.event.FocusEvent evt)
            {
                String cpf = getText();
        
                // validar o cpf que está na variável cpf
                if ( !Util.validarCPF(cpf) )
                {
                    setBackground( Color.RED );
                    right = false;
                }
                else
                {
                    right = true;
                    setBackground( Color.WHITE );
                }
            }
        });
    }

    public boolean isRight()
    {
        return right;
    }

    public void setRight(boolean right)
    {
        if ( right && Util.validarCPF( this.getText() ) )
        {
            this.right = right;
        }
        if ( !right && !Util.validarCPF( this.getText() ) )
        {
            this.right = right;
        }
    }
    
    public Cpf getCpf()
    {
        try
        {
            return new Cpf( this.getText() );
        } 
        catch (InvalidEntryException ex)
        {
            return null;
        }
    }
    
    public void setCpf( Cpf cpf )
    {
        this.setText( cpf.getNumeroCpfFormatado() );
    }
    
    
}
