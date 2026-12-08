package coba.ast;
//mit 2 Operanden
public class BinaryExpr extends Expr {
    public final String op;      // "+", "-", "*", "/", "%", "<", ">", "<=", ">=", "==", "!=", "&&", "||"
    public final Expr left;
    public final Expr right;

    public BinaryExpr(int line, String op, Expr left, Expr right) {
        super(line);
        this.op = op;
        this.left = left;
        this.right = right;
    }
}