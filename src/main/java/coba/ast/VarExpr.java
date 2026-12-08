package coba.ast;
//Verwendung einer Varablen, nur name wird gespeichert, type holt Typechecker aus Symboltabelle
// er checkt als den Type :)
public class VarExpr extends Expr {
    public final String name;

    public VarExpr(int line, String name) {
        super(line);
        this.name = name;
    }
}
