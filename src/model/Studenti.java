package model;

import interfaces.LlogaritMesatare;
import java.util.ArrayList;
import java.util.List;

/*
 * Klasa Studenti
 * Trashëgon nga Personi dhe implementon interface LlogaritMesatare
 */
public class Studenti extends Personi implements LlogaritMesatare {

    // Programi i studimit të studentit
    private String programiStudimit;

    // Statusi akademik (Aktiv, Joaktiv, etj.)
    private String statusiAkademik;

    // Lista e notave – historiku akademik
    private List<Nota> notat;

    /*
     * Konstruktor i klasës Studenti
     */
    public Studenti(String id, String emri, String mbiemri,
                    String programiStudimit, String statusiAkademik) {
        super(id, emri, mbiemri);
        this.programiStudimit = programiStudimit;
        this.statusiAkademik = statusiAkademik;
        this.notat = new ArrayList<>();
    }

    /*
     * Shton një notë në listën e notave të studentit
     */
    public void shtoNote(Nota nota) {
        notat.add(nota);
    }

    /*
     * Kthen listën e notave të studentit
     */
    public List<Nota> getNotat() {
        return notat;
    }

    /*
     * Getter për emrin e studentit
     */
    public String getEmri() {
        return emri;
    }

    /*
     * Getter për mbiemrin e studentit
     */
    public String getMbiemri() {
        return mbiemri;
    }
    // Getter për programin e studimit të studentit
    public String getProgramiStudimit() {
        return programiStudimit;
    }

    /*
     * Llogarit mesataren akademike të studentit
     */
    @Override
    public double llogaritMesataren() {
        if (notat.isEmpty()) return 0;

        double shuma = 0;
        for (Nota n : notat) {
            shuma += n.getVlera();
        }
        return shuma / notat.size();
    }

    /*
     * Shfaq të dhënat bazë të studentit
     */
    @Override
    public void shfaqTeDhenat() {
        System.out.println("Student: " + emri + " " + mbiemri);
    }
}
