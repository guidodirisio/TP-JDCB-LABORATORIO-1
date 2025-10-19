package excepciones;

public class ObjetoDuplicadoException extends DAOException {
    public ObjetoDuplicadoException() {
    }

    public ObjetoDuplicadoException(String message) {
        super(message);
    }

    public ObjetoDuplicadoException(String message, Throwable cause) {
        super(message, cause);
    }

    public ObjetoDuplicadoException(Throwable cause) {
        super(cause);
    }
}
