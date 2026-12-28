package br.univates.barsa.componentes;

import java.awt.Color;
import java.awt.event.FocusEvent;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JFormattedTextField;

public class JDateField extends JFormattedTextField{
    
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                                                            // -> uuuu: ao invés de "yyyy", para não incluir a era (d. C.)
                .withResolverStyle(ResolverStyle.STRICT);
                             // -> verifica se a data é válida. ex: 31/02
    private boolean right;
    // define se o campo pode ser enviado.
    
    public JDateField() throws ParseException {
        this.right = false;
        this.setFormatterFactory(
                new javax.swing.text.DefaultFormatterFactory(
                        new javax.swing.text.MaskFormatter(
                                "##/##/####"
                                // # obriga o usuário a digitar apenas números.
                        )));
        this.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                setBackground(Color.WHITE);
                right = false;
            }

            @Override
            public void focusLost(FocusEvent e) {
                if(getDate() == null){
                    setBackground(Color.RED);
                    right = false;
                } else{
                    setBackground(Color.WHITE);
                    right = true;
                }
            }
        });
    }

    public boolean isRight() {
        return right;
    }

    public void setRight(boolean right) {
        // a dupla condição contribui para verificar o estado real do campo.
        // ex: se right for true, então a data no campo precisa ser válida.
        if(right && getDate() != null){
            this.right = true;
        } else if(!right && getDate() == null){
            this.right = false;
        }
    }
    
    public LocalDate getDate() {
        LocalDate date = null;
        try{
            date = LocalDate.parse(this.getText(), this.formatter);
            if(date.isAfter(LocalDate.now())){
                throw new InvalidDateException();
            }
        } catch(DateTimeParseException ex){}
          catch(InvalidDateException ex){ date = null; }
        
        return date;
    }
    
    public void setDate(LocalDate date){
        if(date != null){
            this.setText(date.format(formatter));
            setBackground(Color.WHITE);
            this.right = true;
        } else{
            this.setText("");
            this.right = false;
        }
        
    }
    
}
