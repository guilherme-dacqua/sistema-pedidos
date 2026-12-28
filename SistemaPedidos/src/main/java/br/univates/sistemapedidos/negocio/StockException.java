package br.univates.sistemapedidos.negocio;

public class StockException extends RuntimeException {
    
    public StockException(String message) {
        super(message);
    }
    
    public StockException() {
        this("Inconsistência com estoque.");
    }
    
}
