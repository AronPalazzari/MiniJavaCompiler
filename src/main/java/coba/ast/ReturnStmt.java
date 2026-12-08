package coba.ast;

public class ReturnStmt extends Stmt {
    public final Expr value; //bei nur return; is der value = null

    public ReturnStmt(int line, Expr value) {
        super(line);
        this.value = value;
    }
}
