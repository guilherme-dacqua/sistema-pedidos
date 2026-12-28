package br.univates.sistemapedidos.negocio;

public class OrderStatusException extends RuntimeException {

    public OrderStatusException(String message) {
        super(message);
    }

}
