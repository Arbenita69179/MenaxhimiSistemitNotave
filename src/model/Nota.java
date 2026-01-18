package model;


 // Përfaqëson një notë të marrë nga studenti në një lëndë

public class Nota {

    // Lënda për të cilën është marrë nota
    private Lenda lenda;

    // Vlera e notës
    private int vlera;

    /*
     * Konstruktor i klasës Nota
     */
    public Nota(Lenda lenda, int vlera) {
        this.lenda = lenda;
        this.vlera = vlera;
    }

    /*
     * Kthen vlerën e notës
     */
    public int getVlera() {
        return vlera;
    }

    /*
     * Kthen lëndën e notës
     */
    public Lenda getLenda() {
        return lenda;
    }
}
