package br.com.univates;

public class UnauthorizedException extends RuntimeException{
    
    private String message;

    public UnauthorizedException() {
        this.message = "Acesso não autorizado.";
    }

    @Override
    public String toString() {
        return this.message;
    }
    
}
