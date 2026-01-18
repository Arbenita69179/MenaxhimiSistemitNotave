package model;

import java.util.ArrayList;
import java.util.List;

/*
 * Klasa Profesori
 * Trashëgon nga Personi
 */
public class Profesori extends Personi {

    // Lista e lëndëve që ligjëron profesori
    private List<Lenda> lendet;

    /*
     * Konstruktor i klasës Profesori
     */
    public Profesori(String id, String emri, String mbiemri) {
        super(id, emri, mbiemri);
        this.lendet = new ArrayList<>();
    }

    /*
     * Shton një lëndë që profesori ligjëron
     */
    public void shtoLende(Lenda lenda) {
        lendet.add(lenda);
    }

    /*
     * Getter për emrin e profesorit
     */
    public String getEmri() {
        return emri;
    }

    /*
     * Getter për mbiemrin e profesorit
     */
    public String getMbiemri() {
        return mbiemri;
    }

    /*
     * Shfaq të dhënat bazë të profesorit
     */
    @Override
    public void shfaqTeDhenat() {
        System.out.println("Profesor: " + emri + " " + mbiemri);
    }
}
