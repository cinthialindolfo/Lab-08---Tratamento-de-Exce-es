package br.ufpb.dcx.dsc.figurinhas.exception;

public class AlbumNotFoundException extends RuntimeException {
    public AlbumNotFoundException(Long id) {
        super("Álbum não encontrado com ID: " + id);
    }
}