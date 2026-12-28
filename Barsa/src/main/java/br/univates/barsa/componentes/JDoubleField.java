package br.univates.barsa.componentes;

import javax.swing.JFormattedTextField;
import javax.swing.text.NumberFormatter;

public class JDoubleField extends JFormattedTextField
{
    private int decimalPlaces;

    public JDoubleField()
    {
        this.decimalPlaces = 2;
        this.formatter(this.decimalPlaces);
    }

    private void formatter(int numDecimalPlaces){
        
        String format = "###,##0.";
        for(int i = 1; i <= numDecimalPlaces; i++){
            format += "0";
        }
        
        setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat(format))));
        setHorizontalAlignment(javax.swing.JTextField.LEFT);
        NumberFormatter nf = (NumberFormatter)this.getFormatter();
        nf.setAllowsInvalid(false);
    }
    
    public int getDecimalPlaces()
    {
        return decimalPlaces;
    }

    public void setDecimalPlaces(int decimalPlaces)
    {
        if (decimalPlaces>0)
        {
            this.decimalPlaces = decimalPlaces;
            this.formatter(this.decimalPlaces);
        }
    }
    
    
    
    /**
     * Retorna o valor digitado pelo usuário no campo.
     * @return o valor double digitado
     */
    public double getDouble()
    {
        double r = 0;
        if (this.getValue() instanceof Double)
        {
            r = (Double)this.getValue();
        }
        else if (this.getValue() instanceof Long)
        {
            Long aux = (Long)this.getValue();
            r = aux.doubleValue();
        }
        return r;
    }
    
    /**
     * Define um valor inicial para o campo.
     * @param value valor double a ser atribuido ao campo
     */
    public void setDouble( double value )
    {
        this.setValue(value);
    }
    
}