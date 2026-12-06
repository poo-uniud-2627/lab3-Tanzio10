// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 6: la Griglia<T>. Scadenza: domenica 29 novembre 2026. Il pezzo mancante: i campi e i corpi dei metodi.
package griglia;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Una griglia di righe × colonne caselle, per qualunque tipo di valore T. Ogni casella è vuota o
 * contiene un valore (mai null). Le righe e le colonne si contano da 0, dall'alto e da sinistra.
 *
 * IL PEZZO MANCANTE: i campi e i corpi dei metodi segnati «scrivete qui». I contratti sono nei commenti.
 * Non cambiate le intestazioni dei metodi (nome, parametri, tipo restituito) né quella della classe.
 */
public class Griglia<T> implements Iterable<T> {
    // scrivete qui i campi che vi servono
    private int righe;
    private int colonne;
    private List<List<T>> griglia = new ArrayList();
    /**
     * Una griglia con tutte le caselle vuote. Se righe < 1 o colonne < 1 lancia IllegalArgumentException.
     */
    public Griglia(int righe, int colonne) {
        if(righe<1 || colonne <1){
            throw new IllegalArgumentException("righe o colonne minori di 0");
        }
        this.righe = righe;
        this.colonne = colonne;
        griglia = createGriglia(righe, colonne);
    }
    private List createGriglia(int righe, int colonne){
        List<List> grigliaProv= new ArrayList();
            for(int i=0; i<righe; i++){
                List<T> nullList = new ArrayList();
                for(int j=0; j<colonne; j++){
                    nullList.add(null);
                }
                grigliaProv.add(nullList);
            }
        return grigliaProv;

    }
    /** Quante righe ha la griglia. */
    public int getRighe() {
        return righe; // scrivete qui
    }

    /** Quante colonne ha la griglia. */
    public int getColonne() {
        return colonne; // scrivete qui
    }

    /** Vero se la casella (riga, colonna) è dentro la griglia. */
    public boolean isDentro(int riga, int colonna) {
        if(riga<righe && colonna < colonne && riga>=0 && colonna>=0) return true;
        else return false; // scrivete qui
    }

    /** Il valore nella casella, null se è vuota. Se la casella è fuori lancia IllegalArgumentException. */
    public T get(int riga, int colonna) {
        if(isDentro(riga, colonna)) return griglia.get(riga).get(colonna);
        else throw new IllegalArgumentException("casella fuori griglia"); // scrivete qui
    }

    /**
     * Mette valore nella casella, al posto di quello che c'era. Se la casella è fuori, o valore è null,
     * lancia IllegalArgumentException e non cambia niente.
     */
    public void metti(int riga, int colonna, T valore) {
        if(!isDentro(riga, colonna) || valore== null) throw new IllegalArgumentException("valori di riga, colonna o valore, non validi");
            List<T> ListaProv = new ArrayList();
            List<T> ListaCopia = griglia.get(riga);
            for(int i=0; i<getColonne(); i++){
                if(i == colonna) ListaProv.add(valore);
                else ListaProv.add(ListaCopia.get(i));
        }
        griglia.set(riga, ListaProv);
    }

    /** Svuota la casella (se era già vuota non cambia niente). Se è fuori lancia IllegalArgumentException. */
    public void svuota(int riga, int colonna) {
        if(!isDentro(riga, colonna)) throw new IllegalArgumentException("Valori riga e colonna fuori griglia");
         List<T> ListaProv = new ArrayList();
            List<T> ListaCopia = griglia.get(riga);
            for(int i=0; i<getColonne(); i++){
                if(i == colonna) ListaProv.add(null);
                else ListaProv.add(ListaCopia.get(i));
        }
        griglia.set(riga, ListaProv);

    }

    /** Vero se la casella è vuota. Se è fuori lancia IllegalArgumentException. */
    public boolean isVuota(int riga, int colonna) {
        if(!isDentro(riga, colonna)) throw new IllegalArgumentException("casella non presente in griglia");
        if(griglia.get(riga).get(colonna)==null)
            return true;
        else return false;
    }

    /** Vero se nessuna casella è vuota. */
    public boolean isPiena() {
         for(List<T> o : griglia){
            for(int i = 0; i< getColonne(); i++){
                if(o.get(i)==null){
                    return false;
                }
            }
         }
         return true;
    }

    /**
     * I valori della riga, da sinistra a destra, con null per le caselle vuote. È una lista nuova: se poi
     * cambia la griglia, la lista non cambia; e se la lista si lascia cambiare, cambiarla non cambia la
     * griglia. Se la riga è fuori lancia IllegalArgumentException.
     */
    public List<T> riga(int riga) {
        if(riga>=getRighe() || riga<0) throw new IllegalArgumentException("riga non esistente");
        List<T> newRighe= new ArrayList();
        List<T> copiaRiga = griglia.get(riga);
        for(int i=0; i< getColonne(); i++){
            newRighe.add(copiaRiga.get(i));
        }
        return newRighe; // scrivete qui
    }

    /**
     * I valori della colonna, dall'alto in basso, con null per le caselle vuote. È una lista nuova, come
     * per riga. Se la colonna è fuori lancia IllegalArgumentException.
     */
    public List<T> colonna(int colonna) {
        if(colonna<0 || colonna>=getColonne()) throw new IllegalArgumentException("colonna non presente in griglia");
        List<T> newColonna = new ArrayList();
        for(List<T> o:griglia){
            for(int i=0; i<getColonne(); i++){
                if(i== colonna){
                    newColonna.add(o.get(colonna));
                }
            }
        }
        return newColonna; // scrivete qui
    }

    /**
     * Tutte le linee della griglia, ognuna una lista nuova come per riga (con null per le caselle vuote):
     * prima le righe (dalla 0), poi le colonne (dalla 0); se la griglia è quadrata, poi la diagonale da (0, 0) a
     * (righe - 1, colonne - 1) e quella da (0, colonne - 1) a (righe - 1, 0).
     */
     public List<List<T>> linee() {
        List<List<T>> linee = new ArrayList<>();
        for(int i = 0; i<getRighe();i++){
            linee.add(riga(i));
        }
        for(int i =0; i<getColonne();i++){
            linee.add(colonna(i));
        }
        if(getRighe()==getColonne()){
            linee.add(diagonaleSinistra());
            linee.add(diagonaleDestra());
        }
        return linee;
    }
    private List<T> diagonaleSinistra(){
        List<T> diagonale = new ArrayList();
        for(int i = 0; i< getRighe(); i++){
            for(int j=0; j<getColonne(); j++){
                if(i==j){
                    diagonale.add(griglia.get(i).get(j));
                }
            }
         }
         return diagonale;
    }
    private List<T> diagonaleDestra(){
        List<T> diagonale = new ArrayList();
        int riga =0;
        int colonna= getColonne()-1;
        for(int i = 0; i< getRighe(); i++){
            for(int j=getColonne()-1; j>=0; j--){
                if(riga==i && colonna==j){
                    diagonale.add(griglia.get(i).get(j));
                    riga++;
                    colonna--;
                }
            }
         }
         return diagonale;
    }

   

    /**
     * Il tris: guarda le linee nell'ordine di linee() e restituisce il valore della prima linea piena di valori
     * uguali (equals): ogni casella della linea è piena, e il suo valore è uguale a quello della prima casella.
     * Se nessuna linea è così, restituisce null.
     * Promette: non cambia la griglia.
     * Esempio: in una Griglia<Segno>, tris() è il segno che ha fatto tris, o null se nessuno l'ha fatto.
     */
    public T tris() {
        for(List<T> o:linee()){
            T elemento = o.get(0);
            boolean equal= true;
            for(int i=0; i<o.size() && elemento!= null && equal;i++){
                if(!elemento.equals(o.get(i))){
                    equal= false;
                }
            }
            if(equal && elemento !=null) return elemento;
        }
        return null; // scrivete qui
    }


    /** I valori delle caselle piene, riga per riga, da sinistra a destra (per il for). Ogni chiamata dà un iteratore
     *  nuovo, che parte dalla prima casella piena. */
    @Override
    public Iterator<T> iterator() {
        List<T> piene = new ArrayList<>();
        for (List<T> riga : griglia) {
            for (T x : riga) {
                if (x != null) piene.add(x);
            }
        }
        return piene.iterator();
    }

    /** La griglia riga per riga, con un punto per le caselle vuote e i valori scritti con il loro toString. */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int r = 0; r < getRighe(); r++) {
            for (int c = 0; c < getColonne(); c++) {
                T x = get(r, c);
                s.append(c == 0 ? "" : " ").append(x == null ? "." : x.toString());
            }
            s.append("\n");
        }
        return s.toString();
    }
}
