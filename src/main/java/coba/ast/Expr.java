package coba.ast;
//Oberklasse aller Ausdrücke
//hat zsätzlich zu line noch den Type
public abstract class Expr extends Node {
    public Type type;       //wird vom Typechecker gesetzt

    protected Expr(int line) {
        super(line);
    }
}
