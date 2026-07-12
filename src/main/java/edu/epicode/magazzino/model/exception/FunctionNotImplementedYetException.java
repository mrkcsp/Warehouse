package edu.epicode.magazzino.model.exception;

/** Marks a menu action intentionally not implemented */
public class FunctionNotImplementedYetException extends RuntimeException {
    public FunctionNotImplementedYetException(String message) {
        super(message);
    }
}
