package edu.epicode.magazzino.model.exception;

/**
 * Wraps IO failure during CSV export to depend on documented exception
 */
public class ExportException extends RuntimeException{
    public ExportException(String message){
        super(message);
    }

    public ExportException(String message, Throwable cause){
        super(message, cause);
    }
}
