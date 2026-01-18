package exception;

/*
 * Exception që hidhet kur nota është jashtë intervalit 5–10
 */
public class NotaJoValideException extends Exception {

    public NotaJoValideException(String mesazh) {
        super(mesazh);
    }
}
