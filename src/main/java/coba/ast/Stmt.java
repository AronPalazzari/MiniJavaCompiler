package coba.ast;
//Oberklasse aller Anweisungen -> nur für Ordnung
public abstract class Stmt extends Node {
    protected Stmt(int line) {
        super(line);
    }
}
