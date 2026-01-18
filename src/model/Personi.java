package model;

/*
 * Kjo është një klasë abstrakte që përfaqëson
 * një person në sistem (Student ose Profesor).
 */
public abstract class Personi {

    // Identifikues unik i personit
    protected String id;

    // Emri dhe mbiemri
    protected String emri;
    protected String mbiemri;

    // Konstruktor bazë
    public Personi(String id, String emri, String mbiemri) {
        this.id = id;
        this.emri = emri;
        this.mbiemri = mbiemri;
    }

    // Metodë abstrakte që detyron klasat trasheguese ta implementojnë
    public abstract void shfaqTeDhenat();
}
