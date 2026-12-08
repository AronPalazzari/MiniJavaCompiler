package coba.ast;
// quasi Oberklasse aller Ast-Klassen
//soll NUR die Zeilennummer speichern für spätere Ausgabe
public abstract class Node {
    public final int line;

    protected Node(int line) {
        this.line = line;
    }
}
