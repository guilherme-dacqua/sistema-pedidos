package br.univates.barsa.componentes;
import javax.swing.JFormattedTextField;
import javax.swing.text.MaskFormatter;

/**
 *
 * @author mouri
 */
public class JFoneField extends JFormattedTextField
{

    public JFoneField()
    {
        try
        {
            MaskFormatter m = new javax.swing.text.MaskFormatter("(##)#####-####");
            m.setPlaceholderCharacter(' ');
            
            this.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(m));
        } catch (java.text.ParseException ex)
        {
            ex.printStackTrace();
        }
    }
    
}
