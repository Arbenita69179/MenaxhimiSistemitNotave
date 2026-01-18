import model.*;
import sherbime.*;
import exception.*;

/*
 * Klasa Main
 */
public class Main {

    public static void main(String[] args) {

        // Krijimi i studentit
        Studenti studenti = new Studenti(
                "S001",
                "Arbenita",
                "Mihalica",
                "Shkenca Kompjuterike",
                "Aktive"
        );

        // Krijimi i profesorit
        Profesori profesori = new Profesori(
                "P001",
                "Ilir",
                "Hoxha"
        );

        // Krijimi i lëndës
        Lenda lendaOOP = new Lenda(
                "CS101",
                "Programim i Orientuar në Objekte",
                6
        );

        // Vendosja e profesorit për lëndën
        lendaOOP.vendosProfesor(profesori);

        // Regjistrimi i studentit në lëndë
        lendaOOP.regjistroStudent(studenti);

        // Krijimi i shërbimit universitar
        SherbimiUniversitar sherbimi = new SherbimiUniversitar();

        // Regjistrimi i notave me trajtim gabimesh
        try {
            sherbimi.regjistroNote(studenti, lendaOOP, 9);
            sherbimi.regjistroNote(studenti, lendaOOP, 10);
        } catch (NotaJoValideException | RegjistrimException e) {
            System.out.println("Gabim: " + e.getMessage());
        }

        // Shfaqja e rezultateve përfundimtare

        System.out.println("Studenti : " + studenti.getEmri() + " " + studenti.getMbiemri());
        System.out.println("Programi : " + studenti.getProgramiStudimit());
        System.out.println("Profesori: " + lendaOOP.getProfesori().getEmri() + " " + lendaOOP.getProfesori().getMbiemri());
        System.out.println("Lënda    : " + lendaOOP.getEmri());
        System.out.println("Mesatarja: " + studenti.llogaritMesataren());

    }
}
