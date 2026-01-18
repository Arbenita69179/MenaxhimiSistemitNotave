package sherbime;

import model.*;
import exception.*;

/*
 * Klasa SherbimiUniversitar
 * Përmban logjikën kryesore të sistemit
 */
public class SherbimiUniversitar {

    /*
     * Regjistron notën e studentit për një lëndë
     */
    public void regjistroNote(Studenti studenti, Lenda lenda, int nota)
            throws NotaJoValideException, RegjistrimException {

        // Kontroll nëse studenti është i regjistruar në lëndë
        if (!lenda.eshteIRegjistruar(studenti)) {
            throw new RegjistrimException(
                    "Studenti nuk është i regjistruar në lëndë."
            );
        }

        // Kontroll i vlefshmërisë së notës
        if (nota < 5 || nota > 10) {
            throw new NotaJoValideException(
                    "Nota duhet të jetë nga 5 deri në 10."
            );
        }

        // Regjistrimi i notës
        studenti.shtoNote(new Nota(lenda, nota));
    }
}
