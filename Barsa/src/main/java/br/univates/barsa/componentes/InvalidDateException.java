package br.univates.barsa.componentes;

public class InvalidDateException extends Exception{
    
    public InvalidDateException(){
        super("O valor informado para data é inválido.");
    }
    
}
