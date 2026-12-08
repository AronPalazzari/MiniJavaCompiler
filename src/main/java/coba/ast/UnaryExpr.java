package coba.ast;
// Operator mit "!", "+" oder "-" vorne
public class UnaryExpr extends Expr {
    public final String op;      // "!", "+" oder "-"
    public final Expr operand;

    public UnaryExpr(int line, String op, Expr operand) {
        super(line);
        this.op = op;
        this.operand = operand;
    }
}