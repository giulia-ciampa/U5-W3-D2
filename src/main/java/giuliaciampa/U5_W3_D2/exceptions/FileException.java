package giuliaciampa.U5_W3_D2.exceptions;

public class FileException extends RuntimeException {
    public FileException(String message) {
        super("errore durante il caricamento del file");
    }
}
