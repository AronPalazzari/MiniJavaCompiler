package coba.ast;

public class WhileStmt extends Stmt {
    public final Expr condition;
    public final Stmt body;

    public WhileStmt(int line, Expr condition, Stmt body) {
        super(line);
        this.condition = condition;
        this.body = body;
    }
}
