package br.ufpb.dcx.dsc.figurinhas.exception;

public class FigurinhaNotFoundException extends RuntimeException {
    public FigurinhaNotFoundException(Long id) {
        super("Figurinha não encontrada com ID: " + id);
    }
}