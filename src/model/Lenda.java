package model;

import java.util.ArrayList;
import java.util.List;

/*
 * Klasa Lenda
 * Përfaqëson një lëndë universitare
 */
public class Lenda {

    // Kodi i lëndës
    private String kodi;

    // Emri i lëndës
    private String emri;

    // Numri i kredive ECTS
    private int ects;

    // Profesori përgjegjës për lëndën
    private Profesori profesori;

    // Lista e studentëve të regjistruar në lëndë
    private List<Studenti> studentet;

    /*
     * Konstruktor i klasës Lenda
     */
    public Lenda(String kodi, String emri, int ects) {
        this.kodi = kodi;
        this.emri = emri;
        this.ects = ects;
        this.studentet = new ArrayList<>();
    }

    /*
     * Regjistron një student në lëndë
     */
    public void regjistroStudent(Studenti studenti) {
        studentet.add(studenti);
    }

    /*
     * Kontrollon nëse studenti është i regjistruar në lëndë
     */
    public boolean eshteIRegjistruar(Studenti studenti) {
        return studentet.contains(studenti);
    }

    /*
     * Vendos profesorin përgjegjës për lëndën
     */
    public void vendosProfesor(Profesori profesori) {
        this.profesori = profesori;
    }

    /*
     * Kthen profesorin e lëndës
     */
    public Profesori getProfesori() {
        return profesori;
    }

    /*
     * Kthen emrin e lëndës
     */
    public String getEmri() {
        return emri;
    }
}
