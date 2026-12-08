package coba.ast;

public class ParseIntExpr extends Expr {
    public final Expr operand; //in der Klammer

    public ParseIntExpr(int line, Expr operand) {
        super(line);
        this.operand = operand;
    }
}
