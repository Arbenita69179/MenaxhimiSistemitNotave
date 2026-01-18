package exception;

/*
 * Hidhet kur studenti nuk është i regjistruar në lëndë.
 */
public class RegjistrimException extends Exception {
    public RegjistrimException(String mesazh) {
        super(mesazh);
    }
}
