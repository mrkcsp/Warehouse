package edu.epicode.magazzino.model.exception;

/**
 * Thrown when a movement tries to remove product's and stock goes below zero
 */
public class InsufficientStockException extends RuntimeException{
    public InsufficientStockException(String message){
        super(message);
    }
}
