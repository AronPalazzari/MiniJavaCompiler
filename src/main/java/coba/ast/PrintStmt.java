package coba.ast;
//sout
public class PrintStmt extends Stmt {
    public final Expr value;

    public PrintStmt(int line, Expr value) {
        super(line);
        this.value = value;
    }
}
